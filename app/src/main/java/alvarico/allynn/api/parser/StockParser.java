package alvarico.allynn.api.parser;

import alvarico.allynn.entity.StockItem;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

public final class StockParser {
    private StockParser() {}

    public static List<StockItem> parse(String response) throws JSONException {
        JSONArray rows = new JSONArray(response);
        List<StockItem> items = new ArrayList<>();

        for (int i = 0; i < rows.length(); i++) {
            JSONObject row = rows.getJSONObject(i);

            String id = row.getString("id");
            String name = row.getString("product");
            String status = row.getString("status");

            items.add(new StockItem(id, name, status));
        }

        return items;
    }
}