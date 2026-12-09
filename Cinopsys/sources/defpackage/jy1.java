package defpackage;

import android.util.Log;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class jy1 implements xb3, u73, kgc, igc, x54, lr6, lvb, oge, oqe {
    public final /* synthetic */ byte q;

    public jy1(gy0 gy0Var) {
        this.q = (byte) 11;
    }

    public static ArrayList f(List list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((dgc) obj) != dgc.u) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(rl2.t0(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            arrayList2.add(((dgc) obj2).q);
        }
        return arrayList2;
    }

    public static byte[] h(List list) {
        dp1 dp1Var = new dp1();
        ArrayList arrayListF = f(list);
        int size = arrayListF.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListF.get(i);
            i++;
            String str = (String) obj;
            dp1Var.j0(str.length());
            dp1Var.p0(str);
        }
        return dp1Var.w(dp1Var.t);
    }

    public static JSONObject i(Map map) throws JSONException {
        map.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap(kk8.Q(map.size()));
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value instanceof List) {
                Iterable iterable = (Iterable) value;
                if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                    Iterator it = iterable.iterator();
                    do {
                        if (!it.hasNext()) {
                            Map mapSingletonMap = Collections.singletonMap("temp_key", new JSONArray((Collection) value));
                            mapSingletonMap.getClass();
                            value = new JSONObject(mapSingletonMap).getJSONArray("temp_key");
                            break;
                        }
                    } while (it.next() instanceof String);
                } else {
                    Map mapSingletonMap2 = Collections.singletonMap("temp_key", new JSONArray((Collection) value));
                    mapSingletonMap2.getClass();
                    value = new JSONObject(mapSingletonMap2).getJSONArray("temp_key");
                    break;
                    break;
                }
            } else if (value instanceof Map) {
                value = i((Map) value);
            }
            linkedHashMap.put(key, value);
        }
        return new JSONObject(linkedHashMap);
    }

    public static ry1 m(wh9 wh9Var, boolean z, boolean z2) {
        if (z) {
            return new q54(r54.q);
        }
        return (wh9Var == wh9.u && z2) ? new q54(r54.t) : p54.i;
    }

    @Override // defpackage.lvb
    public final void a(int i, Serializable serializable) {
        String str;
        switch (i) {
            case 1:
                str = "RESULT_INSTALL_SUCCESS";
                break;
            case 2:
                str = "RESULT_ALREADY_INSTALLED";
                break;
            case 3:
                str = "RESULT_UNSUPPORTED_ART_VERSION";
                break;
            case 4:
                str = "RESULT_NOT_WRITABLE";
                break;
            case 5:
                str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                break;
            case 6:
                str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                break;
            case 7:
                str = "RESULT_IO_EXCEPTION";
                break;
            case 8:
                str = "RESULT_PARSE_EXCEPTION";
                break;
            case 9:
            default:
                str = "";
                break;
            case 10:
                str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                break;
            case 11:
                str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                break;
        }
        if (i == 6 || i == 7 || i == 8) {
            Log.e("ProfileInstaller", str, (Throwable) serializable);
        } else {
            Log.d("ProfileInstaller", str);
        }
    }

    @Override // defpackage.u73
    public final long b(long j, long j2) {
        switch (this.q) {
            case 2:
                float fMax = Math.max(Float.intBitsToFloat((int) (j2 >> 32)) / Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j2 & 4294967295L)) / Float.intBitsToFloat((int) (j & 4294967295L)));
                return (((long) Float.floatToRawIntBits(fMax)) << 32) | (((long) Float.floatToRawIntBits(fMax)) & 4294967295L);
            default:
                float fE = qgl.E(j, j2);
                return (((long) Float.floatToRawIntBits(fE)) << 32) | (((long) Float.floatToRawIntBits(fE)) & 4294967295L);
        }
    }

    @Override // defpackage.oqe
    public final rg5 c(ueg uegVar) {
        return new ba0(mqe.q, (byte) 7);
    }

    @Override // defpackage.lr6
    public final ff8 d(String str) {
        return h5a.q;
    }

    @Override // defpackage.oge
    public final mce e(evg evgVar, JSONObject jSONObject) throws JSONException {
        long jCurrentTimeMillis;
        jSONObject.optInt("settings_version", 0);
        int iOptInt = jSONObject.optInt("cache_duration", 3600);
        double dOptDouble = jSONObject.optDouble("on_demand_upload_rate_per_minute", 10.0d);
        double dOptDouble2 = jSONObject.optDouble("on_demand_backoff_base", 1.2d);
        int iOptInt2 = jSONObject.optInt("on_demand_backoff_step_duration_seconds", 60);
        xb0 xb0Var = jSONObject.has("session") ? new xb0(jSONObject.getJSONObject("session").optInt("max_custom_exception_events", 8)) : new xb0(new JSONObject().optInt("max_custom_exception_events", 8));
        JSONObject jSONObject2 = jSONObject.getJSONObject("features");
        kce kceVar = new kce(jSONObject2.optBoolean("collect_reports", true), jSONObject2.optBoolean("collect_anrs", false), jSONObject2.optBoolean("collect_build_ids", false));
        long j = iOptInt;
        if (jSONObject.has("expires_at")) {
            jCurrentTimeMillis = jSONObject.optLong("expires_at");
        } else {
            jCurrentTimeMillis = (j * 1000) + System.currentTimeMillis();
        }
        return new mce(jCurrentTimeMillis, xb0Var, kceVar, dOptDouble, dOptDouble2, iOptInt2, jSONObject.has("profiling") ? new dx6(jSONObject.getJSONObject("profiling").optBoolean("heap_dump_collection_enabled", false)) : new dx6(new JSONObject().optBoolean("heap_dump_collection_enabled", false)));
    }

    @Override // defpackage.lvb
    public final void g() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override // defpackage.kgc
    public final Object get() {
        switch (this.q) {
            case 11:
                f33 f33VarE = f33.e();
                s06.r(f33VarE);
                return f33VarE;
            default:
                return gwi.a;
        }
    }

    public final void j(String str, String str2) {
        str2.getClass();
        Log.d(str, str2);
    }

    public final void k(String str) {
        str.getClass();
        Log.e("[Purchases] - ERROR", str);
    }

    public final void l(String str, String str2) {
        str2.getClass();
        Log.i(str, str2);
    }

    public final j67 n(long j, Object obj) {
        j67 j67Var = (j67) fqi.h(j, obj);
        if (((agc) j67Var).q) {
            return j67Var;
        }
        agc agcVar = (agc) j67Var;
        int i = agcVar.u;
        agc agcVarF = agcVar.f(i == 0 ? 10 : i << 1);
        fqi.o(obj, j, agcVarF);
        return agcVarF;
    }

    public final void o(String str, String str2) {
        str2.getClass();
        Log.w(str, str2);
    }

    public final String toString() {
        switch (this.q) {
            case 1:
                return "Empty";
            case 26:
                int iHashCode = hashCode();
                jn4.y(16);
                String string = Integer.toString(iHashCode, 16);
                string.getClass();
                return bjb.q("CreationExtras.Key@", string, "<", r1d.a(wzi.class).d(), ">");
            case 28:
                return "SharingStarted.Eagerly";
            case 29:
                return "ReusedSlotId";
            default:
                return super.toString();
        }
    }

    public /* synthetic */ jy1(byte b) {
        this.q = b;
    }
}
