package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.os.Build;
import android.util.Log;
import com.cinopsys.movieshows.R;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.Executor;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public final class oe5 {
    public final Context a;
    public final jd5 b;
    public final Executor c;
    public final s23 d;
    public final s23 e;
    public final s23 f;
    public final z23 g;
    public final a33 h;
    public final g33 i;
    public final pe8 j;
    public final gy0 k;

    public oe5(Context context, jd5 jd5Var, Executor executor, s23 s23Var, s23 s23Var2, s23 s23Var3, z23 z23Var, a33 a33Var, g33 g33Var, pe8 pe8Var, gy0 gy0Var) {
        this.a = context;
        this.b = jd5Var;
        this.c = executor;
        this.d = s23Var;
        this.e = s23Var2;
        this.f = s23Var3;
        this.g = z23Var;
        this.h = a33Var;
        this.i = g33Var;
        this.j = pe8Var;
        this.k = gy0Var;
    }

    public static ArrayList j(JSONArray jSONArray) throws JSONException {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            HashMap map = new HashMap();
            JSONObject jSONObject = jSONArray.getJSONObject(i);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map.put(next, jSONObject.getString(next));
            }
            arrayList.add(map);
        }
        return arrayList;
    }

    public final nfl a() {
        nfl nflVarB = this.d.b();
        nfl nflVarB2 = this.e.b();
        return leg.Z0(nflVarB, nflVarB2).f(this.c, new ne5(this, nflVarB, nflVarB2, (byte) 0));
    }

    public final nfl b() {
        z23 z23Var = this.g;
        long j = ((g33) z23Var.g).a.getLong("minimum_fetch_interval_in_seconds", 43200L);
        HashMap map = new HashMap((HashMap) z23Var.h);
        map.put("X-Firebase-RC-Fetch-Type", "BASE/1");
        return ((s23) z23Var.e).b().f((Executor) z23Var.c, new v23(z23Var, j, map)).k(rd5.q, new qp3((byte) 21));
    }

    public final HashMap c() {
        HashSet<String> hashSet = new HashSet();
        a33 a33Var = this.h;
        hashSet.addAll(a33.b(a33Var.c));
        hashSet.addAll(a33.b(a33Var.d));
        HashMap map = new HashMap();
        for (String str : hashSet) {
            map.put(str, a33Var.d(str));
        }
        return map;
    }

    public final boolean d(String str) {
        Pattern pattern = a33.f;
        Pattern pattern2 = a33.e;
        a33 a33Var = this.h;
        s23 s23Var = a33Var.c;
        String strC = a33.c(s23Var, str);
        if (strC != null) {
            if (pattern2.matcher(strC).matches()) {
                a33Var.a(str, s23Var.c());
                return true;
            }
            if (pattern.matcher(strC).matches()) {
                a33Var.a(str, s23Var.c());
                return false;
            }
        }
        String strC2 = a33.c(a33Var.d, str);
        if (strC2 != null) {
            if (pattern2.matcher(strC2).matches()) {
                return true;
            }
            if (pattern.matcher(strC2).matches()) {
                return false;
            }
        }
        a33.e(str, "Boolean");
        return false;
    }

    public final xb0 e() {
        xb0 xb0Var;
        g33 g33Var = this.i;
        synchronized (g33Var.b) {
            g33Var.a.getLong("last_fetch_time_in_millis", -1L);
            int i = g33Var.a.getInt("last_fetch_status", 0);
            long j = g33Var.a.getLong("fetch_timeout_in_seconds", 60L);
            if (j < 0) {
                throw new IllegalArgumentException(String.format("Fetch connection timeout has to be a non-negative number. %d is an invalid argument", Long.valueOf(j)));
            }
            long j2 = g33Var.a.getLong("minimum_fetch_interval_in_seconds", 43200L);
            if (j2 < 0) {
                throw new IllegalArgumentException("Minimum interval between fetches has to be a non-negative number. " + j2 + " is an invalid argument");
            }
            xb0Var = new xb0(i);
        }
        return xb0Var;
    }

    public final long f(String str) {
        Long lValueOf;
        a33 a33Var = this.h;
        s23 s23Var = a33Var.c;
        u23 u23VarC = s23Var.c();
        Long lValueOf2 = null;
        if (u23VarC != null) {
            try {
                lValueOf = Long.valueOf(u23VarC.b.getLong(str));
            } catch (JSONException unused) {
                lValueOf = null;
            }
        } else {
            lValueOf = null;
        }
        if (lValueOf != null) {
            a33Var.a(str, s23Var.c());
            return lValueOf.longValue();
        }
        u23 u23VarC2 = a33Var.d.c();
        if (u23VarC2 != null) {
            try {
                lValueOf2 = Long.valueOf(u23VarC2.b.getLong(str));
            } catch (JSONException unused2) {
            }
        }
        if (lValueOf2 != null) {
            return lValueOf2.longValue();
        }
        a33.e(str, "Long");
        return 0L;
    }

    public final String g(String str) {
        a33 a33Var = this.h;
        s23 s23Var = a33Var.c;
        String strC = a33.c(s23Var, str);
        if (strC != null) {
            a33Var.a(str, s23Var.c());
            return strC;
        }
        String strC2 = a33.c(a33Var.d, str);
        if (strC2 != null) {
            return strC2;
        }
        a33.e(str, "String");
        return "";
    }

    public final void h(boolean z) {
        HttpURLConnection httpURLConnection;
        pe8 pe8Var = this.j;
        synchronized (pe8Var) {
            e33 e33Var = (e33) pe8Var.t;
            synchronized (e33Var.q) {
                try {
                    e33Var.e = z;
                    p23 p23Var = e33Var.g;
                    if (p23Var != null) {
                        p23Var.i(z);
                    }
                    if (Build.VERSION.SDK_INT >= 26 && z && (httpURLConnection = e33Var.f) != null) {
                        httpURLConnection.disconnect();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (!z) {
                pe8Var.e();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x007d A[Catch: IOException -> 0x0087, IOException | XmlPullParserException -> 0x0089, TryCatch #3 {IOException | XmlPullParserException -> 0x0089, blocks: (B:3:0x000a, B:5:0x0010, B:6:0x0017, B:11:0x002b, B:36:0x0082, B:14:0x0033, B:18:0x0043, B:19:0x0047, B:25:0x0055, B:29:0x0063, B:31:0x006b, B:35:0x007d, B:32:0x0070, B:34:0x0078), top: B:49:0x000a }] */
    public final nfl i() {
        Context context = this.a;
        HashMap map = new HashMap();
        try {
            Resources resources = context.getResources();
            if (resources == null) {
                Log.e("FirebaseRemoteConfig", "Could not find the resources of the current context while trying to set defaults from an XML.");
            } else {
                XmlResourceParser xml = resources.getXml(R.xml.remote_config_defaults);
                String name = null;
                String text = null;
                String text2 = null;
                for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                    if (eventType == 2) {
                        name = xml.getName();
                    } else if (eventType == 3) {
                        if (xml.getName().equals("entry")) {
                            if (text == null || text2 == null) {
                                Log.w("FirebaseRemoteConfig", "An entry in the defaults XML has an invalid key and/or value tag.");
                            } else {
                                map.put(text, text2);
                            }
                            text = null;
                            text2 = null;
                        }
                        name = null;
                    } else if (eventType == 4 && name != null) {
                        int iHashCode = name.hashCode();
                        if (iHashCode != 106079) {
                            if (iHashCode == 111972721 && name.equals("value")) {
                                text2 = xml.getText();
                            } else {
                                Log.w("FirebaseRemoteConfig", "Encountered an unexpected tag while parsing the defaults XML.");
                            }
                        } else if (name.equals("key")) {
                            text = xml.getText();
                        } else {
                            Log.w("FirebaseRemoteConfig", "Encountered an unexpected tag while parsing the defaults XML.");
                        }
                    }
                }
            }
        } catch (IOException | XmlPullParserException e) {
            Log.e("FirebaseRemoteConfig", "Encountered an error while parsing the defaults XML file.", e);
        }
        try {
            t23 t23VarD = u23.d();
            t23VarD.a = new JSONObject(map);
            return this.f.d(t23VarD.a()).k(rd5.q, new qp3((byte) 22));
        } catch (JSONException e2) {
            Log.e("FirebaseRemoteConfig", "The provided defaults map could not be processed.", e2);
            return leg.l0(null);
        }
    }
}
