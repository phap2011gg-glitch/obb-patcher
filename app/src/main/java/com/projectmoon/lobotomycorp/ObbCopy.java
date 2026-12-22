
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
        if (getContext() == null) return false;

        File dir = getContext().getObbDir();
        if (!dir.exists() && !dir.mkdirs()) return false;

        File dest = new File(dir, OBB_NAME);
        if (dest.isFile() && dest.length() > 0) return true;

        File temp = new File(dir, OBB_NAME + ".tmp");

        try (InputStream in = getContext().getAssets().open(OBB_NAME);
             OutputStream out = new FileOutputStream(temp)) {

            byte[] buffer = new byte[65536];
            int n;
            while ((n = in.read(buffer)) != -1) {
                out.write(buffer, 0, n);
            }

            out.flush();

            if (dest.exists() && !dest.delete())
                throw new IOException("Cannot delete old OBB");

            if (!temp.renameTo(dest))
                throw new IOException("Cannot move OBB");

            Log.i(TAG, "OBB copied successfully");
            return true;

        } catch (IOException e) {
            Log.e(TAG, "OBB copy failed", e);
            if (temp.exists()) temp.delete();
            return false;
        }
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
