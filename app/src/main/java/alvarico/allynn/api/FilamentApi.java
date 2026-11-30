package alvarico.allynn.api;

import java.util.HashMap;
import java.util.Map;

import android.content.Context;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

public class FilamentApi {

    private String url = "https://filament-api.onrender.com/api";

    public FilamentApi(){}

    public void getAllStock(Context context, String idToken) {
        String urlStock = url + "/stock";
        RequestQueue queue = Volley.newRequestQueue(context);

        StringRequest request = new StringRequest(Request.Method.GET, urlStock,
                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        System.out.println("StockApiTest: " + response);
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        if (error.networkResponse != null) {
                            System.out.println("StockApiTest: HTTP " + error.networkResponse.statusCode);
                        } else {
                            System.out.println("StockApiTest: No HTTP response: "
                                    + error.getClass().getSimpleName());
                        }
                    }
                }
        ) {
            @Override
            public Map<String, String> getHeaders() {
                Map<String, String> headers = new HashMap<>();
                headers.put("Authorization", "Bearer " + idToken);
                return headers;
            }
        };

        queue.add(request);
    }
}
