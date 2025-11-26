package com.example.appnotas;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;

public interface TranslateService {

    // Usamos la API gratuita de MyMemory
    @GET("get")
    Call<TranslationResponse> translate(
            @Query("q") String text,
            @Query("langpair") String langPair
    );
}
