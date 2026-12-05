package alvarico.allynn;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.google.firebase.auth.FirebaseAuth;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.auth.GetTokenResult;

import java.util.List;

import alvarico.allynn.api.FilamentApi;
import alvarico.allynn.entity.StockAdapter;
import alvarico.allynn.entity.enums.FilamentVariant;
import alvarico.allynn.entity.enums.Status;
import alvarico.allynn.entity.StockItem;
import alvarico.allynn.entity.StockItemObjectInput;
import alvarico.allynn.entity.enums.abs.ABSVariant;
import alvarico.allynn.entity.enums.pla.PLAVariant;
import alvarico.allynn.entity.enums.tpu.TPUVariant;
import alvarico.allynn.listener.OnEditClickListener;
import alvarico.allynn.listener.OnDeleteClickListener;

public class MainActivity extends AppCompatActivity {

    private EditText editTextEmail;
    private EditText editTextPassword;
    private Button btnSignIn;
    private Button btnDelete;
    private FirebaseAuth auth;

    private String email;
    private String password;

    List<StockItem> items;

    private FilamentApi api;

    public MainActivity(){

    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        appInitialise();

        componentInit();
        System.out.println(signInButton(btnSignIn));
    }

    public void appInitialise(){
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(bars.left, bars.top, bars.right, bars.bottom);
            return insets;
        });
    }

    public void componentInit(){
        this.auth = FirebaseAuth.getInstance();

        api = new FilamentApi(this);

        this.editTextEmail = findViewById(R.id.txtEmail);
        this.editTextPassword = findViewById(R.id.txtPassword);
        this.btnSignIn = findViewById(R.id.btnSignIn);

        // Delete belongs to a stock row, so StockAdapter finds the button.
//        this.btnDelete = findViewById(R.id.btnDeleteStock);
    }

    public void signIn(){
        this.email = editTextEmail.getText().toString().trim();
        this.password = editTextPassword.getText().toString();

        if (email.isEmpty() || password.isEmpty()) {
            toast("Enter your email and password.").show();
            return;
        }

        System.out.println("Enter line 51");

        // Keep these old debug lines for reference without printing credentials.
//        System.out.println("Email: " + email);
//        System.out.println("Password: " + password);

        System.out.println("Task Block Line Code");

        btnSignIn.setEnabled(false);

        auth.signInWithEmailAndPassword(email, password)
                .addOnCompleteListener(this, task -> {
                    btnSignIn.setEnabled(true);

                    if (task.isSuccessful()) {
                        setContentView(R.layout.activity_dashboard);
                        stockApi();
                    } else {
                        toast("Sign-in failed. Check your credentials and try again.").show();
                    }
                });
        System.out.println("End Block");
    }

    public String signInButton(Button btn) {
        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                signIn();
                toast("Success");
            }
        });
        return "Clicked : " + btn.getText();
    }

    private void stockApi() {
        FirebaseUser user = auth.getCurrentUser();
        String idToken;

//        StockItemObjectInput sioi = new StockItemObjectInput("Elegoo", "PLA", "Basic", 1000, "Black", "Reorder");
//        StockItemObjectInput sioi = addStockItem("SUNLU", "PLA", "Basis", 1000, "Black", Status.AVAILABLE);

        if (user == null) {
            System.out.println("StockApi: No signed-in user");
            return;
        }

        user.getIdToken(false)
                .addOnCompleteListener(this, new OnCompleteListener<GetTokenResult>() {
                    @Override
                    public void onComplete(Task<GetTokenResult> task) {
                        if (!task.isSuccessful() || task.getResult() == null) {
                            System.out.println("StockApi: Could not get Firebase ID token");
                            return;
                        }

                        String idToken = task.getResult().getToken();

                        if (idToken == null || idToken.isEmpty()) {
                            System.out.println("StockApi: Firebase ID token was empty");
                            return;
                        }
//                        sioi.buildObject("Elegoo", "PLA", "Basic", 1000, "Black", "Reorder");
//                        System.out.println("Adding Data");
//                        api.addStock(idToken, sioi);
//                        System.out.println("Fetching Stocks");
//                        api.fetchStock(idToken);
////                        sioi.buildObject("Bambu", "PLA", "Matte", 1000, "White", "AVAILABLE");
//                        api.addTestStock(idToken, new StockItemObjectInput("Bambu", "PLA", "Matte", 1000, "White", "AVAILABLE"));
//                        System.out.println("Fetching Stocks");
//                        api.fetchStock(idToken);
//                        System.out.println("Deleting Object");
//                        api.deleteStock(idToken, "vmKfOQhft6UUIjupSHVX");
//                        System.out.println("Delete Object Done");
//                        System.out.println("Fetching Stocks");

//                        api.updateStockStatus(idToken, "Xs9puyzcwnr4zIcgEFty", "AVAILABLE");
//                        api.fetchStock(idToken);
//                        addStockItem(idToken, "Elegoo", PLAVariant.GLOW, 1000, "Blue", Status.AVAILABLE);
                        setupAddButton(idToken);
                        getStockItems(idToken);
                    }
                });
    }

    public void getStockItems(String idToken) {
        System.out.println("MainActivity -> getStockItems: Called method");
        RecyclerView recyclerStock = findViewById(R.id.recyclerStock);
        recyclerStock.setLayoutManager(new LinearLayoutManager(this));
        api.fetchStock(idToken, new Response.Listener<List<StockItem>>() {
            @Override
            public void onResponse(List<StockItem> fetchedItems) {
                MainActivity.this.items = fetchedItems;

//                for (StockItem item : fetchedItems) {
//                    System.out.println("MainActivity: "
//                            + item.getId() + " | "
//                            + item.getName() + " | "
//                            + item.getStatus());
//                }
//                recyclerStock.setAdapter(new StockAdapter(fetchedItems));
                StockAdapter adapter = new StockAdapter(
                        fetchedItems,
                        new OnEditClickListener() {
                            @Override
                            public void onEditClick(StockItem item) {
                                System.out.println("MainActivity -> onEditClick: Line 200");
                                editStockItem(idToken, item);
//                                toast("Edit received: " + item.getName()).show();
                            }
                        },
                        new OnDeleteClickListener() {
                            @Override
                            public void onDeleteClick(StockItem item) {
                                // Delete the tapped row with one press.
                                deleteStockItem(idToken, item);
                            }
                        }
                );

                recyclerStock.setAdapter(adapter);
                System.out.println("MainActivity -> getStockItems: Finished method");
            }
        });
    }

    private void editStockItem(final String idToken, StockItem item) {
        String currentStatus = item.getStatus();
        String newStatus;

        // Decide what the tapped item's new status should be.
        if ("AVAILABLE".equals(currentStatus)) {
            newStatus = "Reorder";
        } else if ("Reorder".equals(currentStatus)) {
            newStatus = "AVAILABLE";
        } else {
            toast("Cannot edit this item's status.").show();
            return;
        }

        // Save by ID, so only the tapped record changes.
        api.updateStockStatus(
                idToken,
                item.getId(),
                newStatus,
                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        // Reload the list after the save succeeds.
                        getStockItems(idToken);
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        toast("Could not update stock status.").show();
                    }
                }
        );
    }

    private void setupAddButton(final String idToken) {
        Button btnAdd = findViewById(R.id.btnAdd);

        btnAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                addStockItem(
                        idToken,
                        "Bambu",
                        ABSVariant.STANDARD,
                        1000, // grams
                        "Green",
                        Status.AVAILABLE
                );
            }
        });
    }

    public void addStockItem(String idToken, String brand, FilamentVariant variant, int weight, String color, Status status){
        System.out.println("Adding Data");
        StockItemObjectInput newItem = new StockItemObjectInput(brand, variant.getMaterial(), variant.getVariantValue(), weight, color, status.toString()
        );
        api.addStock(idToken, newItem, new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {
                getStockItems(idToken);
            }
        });
    }

    private void deleteStockItem(final String idToken, StockItem item) {
        System.out.println("MainActivity -> deleteStockItem: Clicked ");
        api.deleteStock(idToken, item.getId(),
                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        System.out.println("MainActivity -> deleteStockItem -> onResponse: Clicked");
                        getStockItems(idToken);
                        System.out.println("Deleted Success!");
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        toast("Could not delete stock item.").show();
                    }
                }
        );
    }

    public Toast toast(String message){
        return Toast.makeText(this, message, Toast.LENGTH_SHORT);
    }
}