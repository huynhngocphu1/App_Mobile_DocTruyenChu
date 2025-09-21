package com.example.huynhngocphu_doan.taskbar;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;

import com.example.huynhngocphu_doan.Activity.listTruyenAllActivity;
import com.example.huynhngocphu_doan.Adapter.BestTruyenAdapter;
import com.example.huynhngocphu_doan.Adapter.ListTruyenAdapter;
import com.example.huynhngocphu_doan.Domain.Truyen;
import com.example.huynhngocphu_doan.R;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.DocumentChange;
import com.google.firebase.firestore.EventListener;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.FirebaseFirestoreException;
import com.google.firebase.firestore.Query;
import com.google.firebase.firestore.QuerySnapshot;

import java.util.ArrayList;
import java.util.Objects;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link HomeFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class HomeFragment extends Fragment {
    ProgressBar progressBarBestTruyen, progressBarListTruyen;
    RecyclerView ViewBestTruyen, ViewListTruyen;
    TextView txtAlltruyen,txtTenMacDinh;
    FirebaseAuth myAuth;
    FirebaseFirestore database;

    // TODO: Rename parameter arguments, choose names that match
    // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";

    // TODO: Rename and change types of parameters
    private String mParam1;
    private String mParam2;

    public HomeFragment() {
        // Required empty public constructor
    }

    @Override
    public void onStop() {
        super.onStop();
    }

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);

    }

    /**
     * Use this factory method to create a new instance of
     * this fragment using the provided parameters.
     *
     * @param param1 Parameter 1.
     * @param param2 Parameter 2.
     * @return A new instance of fragment HomeFragment.
     */
    // TODO: Rename and change types and number of parameters
    public static HomeFragment newInstance(String param1, String param2) {
        HomeFragment fragment = new HomeFragment();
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
       View view = inflater.inflate(R.layout.fragment_home, container, false);
        progressBarBestTruyen = view.findViewById(R.id.progressBarBestTruyen);
        progressBarListTruyen = view.findViewById(R.id.progressBarList);
        txtAlltruyen = view.findViewById(R.id.txtAlltruyen);
        ViewBestTruyen = view.findViewById(R.id.ViewBestTruyen);
        ViewListTruyen = view.findViewById(R.id.ViewList);
        txtTenMacDinh = view.findViewById(R.id.txtTenMacDinh);
        database = FirebaseFirestore.getInstance();
        myAuth = FirebaseAuth.getInstance();
        initBestTruyen();
        initListTruyen();
        goToList();
        //setInfo();
        // Inflate the layout for this fragment
        return view;
    }

    private void goToList() {
        txtAlltruyen.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent goToList = new Intent(getActivity(), listTruyenAllActivity.class);
                startActivity(goToList);
            }
        });
    }

    private void initListTruyen() {
        progressBarListTruyen.setVisibility(View.VISIBLE);
        Query queryList = database.collection("story").whereEqualTo("truyenHot",true);
        ArrayList<Truyen> list = new ArrayList<>();
       queryList
                .addSnapshotListener(new EventListener<QuerySnapshot>() {
                    @Override
                    public void onEvent(@Nullable QuerySnapshot value, @Nullable FirebaseFirestoreException error) {
                        if (value != null && Objects.requireNonNull(value) != null) {
                            // Sử dụng dữ liệu tại đây
                            for (DocumentChange dc : Objects.requireNonNull(value).getDocumentChanges()){
                                list.add(dc.getDocument().toObject(Truyen.class));
                            }
                        } else {
                            return;
                        }
                        if (list.size()>0){
                           ViewListTruyen.setLayoutManager(new GridLayoutManager(getActivity(),2));
                            RecyclerView.Adapter adapter = new ListTruyenAdapter(list);
                            ViewListTruyen.setAdapter(adapter);
                        }
                        progressBarListTruyen.setVisibility(View.GONE);
                    }
                });
    }

    private void initBestTruyen() {
        progressBarBestTruyen.setVisibility(View.VISIBLE);
        ArrayList<Truyen> list = new ArrayList<>();
        Query query = database.collection("story").whereEqualTo("truyenHot",true);
                query.addSnapshotListener(new EventListener<QuerySnapshot>() {
                    @Override
                    public void onEvent(@Nullable QuerySnapshot value, @Nullable FirebaseFirestoreException error) {
                        if (value != null && Objects.requireNonNull(value) != null){
                            for (DocumentChange dc : Objects.requireNonNull(value).getDocumentChanges()){
                                list.add(dc.getDocument().toObject(Truyen.class));
                            }
                        } else {
                            return;
                        }
                            if (list.size()>0){
                                ViewBestTruyen.setLayoutManager(new LinearLayoutManager(getActivity(),LinearLayoutManager.HORIZONTAL,false));
                                RecyclerView.Adapter adapter = new BestTruyenAdapter(list);
                                ViewBestTruyen.setAdapter(adapter);
                            }
                        progressBarBestTruyen.setVisibility(View.GONE);
                        }
                });
    }


}