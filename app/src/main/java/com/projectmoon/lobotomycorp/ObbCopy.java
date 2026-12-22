package com.projectmoon.lobotomycorp;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.util.Log;
import java.io.*;

public final class ObbCopy extends ContentProvider {
    private static final String TAG = "ObbCopy";
    private static final String OBB_NAME =
        "main.1.com.projectmoon.lobotomycorp.obb";

    @Override
    public boolean onCreate() {
        return true;
    }

    @Override
    public Cursor query(Uri u, String[] p, String s,
                        String[] a, String o) { return null; }

    @Override
    public String getType(Uri u) { return null; }

    @Override
    public Uri insert(Uri u, ContentValues v) { return null; }

    @Override
    public int delete(Uri u, String s, String[] a) { return 0; }

    @Override
    public int update(Uri u, ContentValues v, String s,
                      String[] a) { return 0; }
}
