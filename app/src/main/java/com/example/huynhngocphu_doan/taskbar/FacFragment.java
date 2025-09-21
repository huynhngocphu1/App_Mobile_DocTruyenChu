package com.example.huynhngocphu_doan.taskbar;

import android.app.Activity;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import com.example.huynhngocphu_doan.Adapter.FacTruyenAdapter;
import com.example.huynhngocphu_doan.Adapter.ListTruyenAdapter;
import com.example.huynhngocphu_doan.Domain.Truyen;
import com.example.huynhngocphu_doan.R;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.DocumentChange;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.EventListener;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.FirebaseFirestoreException;
import com.google.firebase.firestore.Query;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import com.google.firebase.firestore.QuerySnapshot;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link FacFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class FacFragment extends Fragment {
    RecyclerView lv_Fac;
    FirebaseAuth myAuth;
    FirebaseFirestore database;
    String IdOfUser, IdOfStory;

    // TODO: Rename parameter arguments, choose names that match
    // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";

    // TODO: Rename and change types of parameters
    private String mParam1;
    private String mParam2;

    public FacFragment() {
        // Required empty public constructor
    }

    /**
     * Use this factory method to create a new instance of
     * this fragment using the provided parameters.
     *
     * @param param1 Parameter 1.
     * @param param2 Parameter 2.
     * @return A new instance of fragment FacFragment.
     */
    // TODO: Rename and change types and number of parameters
    public static FacFragment newInstance(String param1, String param2) {
        FacFragment fragment = new FacFragment();
        Bundle args = new Bundle();
        args.putString(ARG_PARAM1, param1);
        args.putString(ARG_PARAM2, param2);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            mParam1 = getArguments().getString(ARG_PARAM1);
            mParam2 = getArguments().getString(ARG_PARAM2);
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_fac, container, false);
        lv_Fac = view.findViewById(R.id.RecyView_Fac);
        database = FirebaseFirestore.getInstance();
        myAuth = FirebaseAuth.getInstance();
        initFac();
        // Inflate the layout for this fragment
        return view;
    }
    private void initFac() {
        String UserId = myAuth.getCurrentUser().getUid();
        ArrayList<Truyen> list = new ArrayList<>();
        DocumentReference docRef = database.collection("Users").document(UserId);
        Query query = database.collection("story");
        docRef.get().addOnSuccessListener(new OnSuccessListener<DocumentSnapshot>() {
            @Override
            public void onSuccess(DocumentSnapshot documentSnapshot) {
                if (documentSnapshot.exists()){
                    ArrayList favouriteList = (ArrayList) documentSnapshot.get("favourite");
                        query.addSnapshotListener(new EventListener<QuerySnapshot>() {
                            @Override
                            public void onEvent(@Nullable QuerySnapshot value, @Nullable FirebaseFirestoreException error) {
                                if (value != null && Objects.requireNonNull(value) != null) {
                                    // Sử dụng dữ liệu tại đây
                                    for (DocumentChange dc : Objects.requireNonNull(value).getDocumentChanges()){
                                        for (int i=0;i<favouriteList.size();i++){
                                            if (dc.getDocument().get("storyID").equals(favouriteList.get(i).toString())){
                                                list.add(dc.getDocument().toObject(Truyen.class));
                                            }
                                        }
                                    }
                                } else {
                                    return;
                                }
                                if (list.size()>0){
                                    lv_Fac.setLayoutManager(new GridLayoutManager(getActivity(),1));
                                    RecyclerView.Adapter adapter = new FacTruyenAdapter(list);
                                    lv_Fac.setAdapter(adapter);
                                }
                            }
                        });
                }
            }
        })
                .addOnFailureListener(new OnFailureListener() {
                    @Override
                    public void onFailure(@NonNull Exception e) {
                        Toast.makeText(getContext(), "Fall", Toast.LENGTH_SHORT).show();
                    }
                });
    }
}