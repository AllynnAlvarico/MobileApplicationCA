package alvarico.allynn.api;

import android.content.Context;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONException;
import org.json.JSONObject;

import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import alvarico.allynn.api.parser.StockParser;
import alvarico.allynn.entity.StockItem;
import alvarico.allynn.entity.StockItemObjectInput;

public class FilamentApi {

    private static final String STOCK_URL =
            "https://filament-api-3ugw.onrender.com/api/stock";

    private final RequestQueue requestQueue;
    private List<StockItem> items;

    public FilamentApi(Context context) {
        requestQueue = Volley.newRequestQueue(context.getApplicationContext());
    }

    public void fetchStock(final String idToken, final Response.Listener<List<StockItem>> resultListener) {

        StringRequest request = new StringRequest(
                Request.Method.GET,
                STOCK_URL,
                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        try {
                            items = StockParser.parse(response);
                            resultListener.onResponse(items);

//                            System.out.println("FilamentApi -> fetchStock: Parsed "
//                                    + items.size() + " item(s)");
//
//                            for (StockItem item : items) {
//                                System.out.println("FilamentApi -> fetchStock: "
//                                        + item.getId() + " | "
//                                        + item.getName() + " | "
//                                        + item.getStatus());
//                            }
                        } catch (JSONException e) {
                            System.out.println(
                                    "FilamentApi -> fetchStock: Could not parse stock response");
                        }
                    }
                },
                stockErrorListener("Fetch")
        ) {
            @Override
            public Map<String, String> getHeaders() {
                Map<String, String> headers = new HashMap<>();
                headers.put("Authorization", "Bearer " + idToken);
                return headers;
            }
        };

        request.setShouldCache(false);
        requestQueue.add(request);
    }

    public void addStock(final String idToken, StockItemObjectInput sioi,  final Response.Listener<String> onAdded) {
        JSONObject body = new JSONObject();

        try {
            body.put("brand", sioi.getBrand());
            body.put("material", sioi.getMaterial());
            body.put("type", sioi.getType());
            body.put("weight", sioi.getWeight());
            body.put("colour", sioi.getColor());
            body.put("status", sioi.getStatus());
        } catch (JSONException e) {
            System.out.println("FilamentApi -> addStock:: Could not build test item");
            return;
        }

        final byte[] requestBody = body.toString().getBytes(StandardCharsets.UTF_8);
        StringRequest request = request(idToken, requestBody, onAdded);

        request.setShouldCache(false);
        requestQueue.add(request);
    }

    public void updateStockStatus(final String idToken, final String stockId, String status,final Response.Listener<String> onUpdated, final Response.ErrorListener onError) {
        String url = STOCK_URL + "/" + stockId;

        JSONObject body = new JSONObject();

        try {
            body.put("status", status);
        } catch (JSONException e) {
            System.out.println("FilamentApi -> updateStockStatus: Could not build update request");
            onError.onErrorResponse(new VolleyError(e));
            return;
        }

        final byte[] requestBody = body.toString().getBytes(StandardCharsets.UTF_8);

        StringRequest request = new StringRequest(
                Request.Method.PATCH,
                url,
                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        try {
                            JSONObject updated = new JSONObject(response);
                            System.out.println("FilamentApi -> updateStockStatus: Updated "
                                    + updated.getString("id") + " | "
                                    + updated.getString("status"));
                        } catch (JSONException e) {
                            System.out.println("FilamentApi -> updateStockStatus: Update succeeded, but could not read the response");
                        }
                        onUpdated.onResponse(response);
                    }
                },
                stockErrorListener("Update")
        ) {
            @Override
            public Map<String, String> getHeaders() {
                Map<String, String> headers = new HashMap<>();
                headers.put("Authorization", "Bearer " + idToken);
                return headers;
            }
            @Override
            public byte[] getBody() {
                return requestBody;
            }
            @Override
            public String getBodyContentType() {
                return "application/json; charset=UTF-8";
            }
        };

        request.setShouldCache(false);
        requestQueue.add(request);
    }

    public void deleteStock(
            final String idToken,
            final String stockId,
            Response.Listener<String> onDeleted,
            Response.ErrorListener onError
    ) {
        String url = STOCK_URL + "/" +stockId;

        StringRequest request = new StringRequest(
                Request.Method.DELETE,
                url,
                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        System.out.println("FilamentApi -> deleteStock: Delete succeeded for " + stockId);
                        System.out.println("Deleting UI data from recycler");
                        onDeleted.onResponse(response);
                        System.out.println("UI Refreshed");
                    }
                },
                stockErrorListener("Delete")
        ) {
            @Override
            public Map<String, String> getHeaders() {
                Map<String, String> headers = new HashMap<>();
                headers.put("Authorization", "Bearer " + idToken);
                return headers;
            }
        };

        request.setShouldCache(false);
        requestQueue.add(request);
    }

    private Response.ErrorListener stockErrorListener(final String operation) {
        return new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
                if (error.networkResponse != null) {
                    System.out.println("StockApi: " + operation
                            + " failed, HTTP " + error.networkResponse.statusCode);
                } else {
                    System.out.println("StockApi: " + operation
                            + " failed: " + error.getClass().getSimpleName());
                }
            }
        };
    }

    public StringRequest request(final String idToken, byte[] requestBody, final Response.Listener<String> onAdded) {
        return new StringRequest(Request.Method.POST, STOCK_URL,
                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        try {
                            JSONObject created = new JSONObject(response);
                            System.out.println("StockApi: Created ID "
                                    + created.getString("id"));
                        } catch (JSONException e) {
                            System.out.println(
                                    "StockApi: POST succeeded, but could not read the ID");
                        }
                        onAdded.onResponse(response);
                    }
                },
                stockErrorListener("Add")
        ) {
            @Override
            public Map<String, String> getHeaders() {
                Map<String, String> headers = new HashMap<>();
                headers.put("Authorization", "Bearer " + idToken);
                return headers;
            }

            @Override
            public byte[] getBody() {
                return requestBody;
            }

            @Override
            public String getBodyContentType() {
                return "application/json; charset=UTF-8";
            }
        };
    }
}