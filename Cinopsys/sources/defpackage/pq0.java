package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class pq0 implements h0l {
    public int q;
    public Object t;
    public Object u;
    public Object v;
    public Object w;

    public pq0(HttpURLConnection httpURLConnection) throws IOException {
        ArrayList arrayList = new ArrayList();
        this.v = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.w = arrayList2;
        this.u = httpURLConnection;
        int responseCode = httpURLConnection.getResponseCode();
        this.q = responseCode == -1 ? 0 : responseCode;
        this.t = httpURLConnection.getResponseMessage();
        for (Map.Entry<String, List<String>> entry : httpURLConnection.getHeaderFields().entrySet()) {
            String key = entry.getKey();
            if (key != null) {
                for (String str : entry.getValue()) {
                    if (str != null) {
                        arrayList.add(key);
                        arrayList2.add(str);
                    }
                }
            }
        }
    }

    public final qq0 a() {
        return new qq0((String) this.t, (String) this.u, (String) this.v, (nr0) this.w, this.q);
    }

    /* JADX WARN: Not initialized variable reg: 1, insn: 0x0010: MONITOR_EXIT (r1 I:??[OBJECT, ARRAY]) A[Catch: all -> 0x0012, TRY_ENTER, TRY_LEAVE] (LINE:17), block:B:11:0x0010 */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // defpackage.h0l
    public final synchronized void b(String str, String str2) {
        Object obj;
        try {
            k(1, 0L, "param_dropped_count", str2);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final f9a c() {
        InputStream errorStream;
        HttpURLConnection httpURLConnection = (HttpURLConnection) this.u;
        try {
            errorStream = httpURLConnection.getInputStream();
        } catch (IOException unused) {
            errorStream = httpURLConnection.getErrorStream();
        }
        if (errorStream == null) {
            return null;
        }
        return new f9a(this, errorStream);
    }

    public final void d(nr0 nr0Var) {
        this.w = nr0Var;
    }

    public final void e(String str) {
        this.u = str;
    }

    public final void f(String str) {
        this.v = str;
    }

    public final void g(int i) {
        this.q = i;
    }

    public final void h(String str) {
        this.t = str;
    }

    /* JADX WARN: Not initialized variable reg: 1, insn: 0x0010: MONITOR_EXIT (r1 I:??[OBJECT, ARRAY]) A[Catch: all -> 0x0012, TRY_ENTER, TRY_LEAVE] (LINE:17), block:B:11:0x0010 */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public final synchronized void i(String str) {
        Object obj;
        try {
            k(1, 0L, "event_dropped_count", str);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void j(int i, String str, String str2) {
        k(i, 0L, str, str2);
    }

    public final synchronized void k(int i, long j, String str, String str2) {
        HashMap map = (HashMap) this.u;
        Map map2 = (Map) map.get(str);
        if (map2 == null) {
            map2 = new HashMap();
            map.put(str, map2);
        }
        if (str2 == null) {
            str2 = "";
        }
        Integer num = (Integer) map2.get(str2);
        map2.put(str2, Integer.valueOf(num == null ? i : num.intValue() + i));
        u8l u8lVar = (u8l) this.t;
        if (((f4l) u8lVar.q).v.j0(null, z0l.k1) && j != 0) {
            HashMap map3 = (HashMap) this.v;
            Map map4 = (Map) map3.get(str);
            if (map4 == null) {
                map4 = new HashMap();
                map3.put(str, map4);
            }
            Long l = (Long) map4.get(str2);
            if (l != null) {
                j += l.longValue();
            }
            map4.put(str2, Long.valueOf(j));
        }
        int i2 = this.q + i;
        this.q = i2;
        if (i2 >= 50) {
            a0l a0lVar = (a0l) this.w;
            if (a0lVar != null) {
                a0lVar.d();
            }
            u8lVar.g().j0(new m70((Object) this, (byte) 15));
            return;
        }
        a0l a0lVar2 = (a0l) this.w;
        byte b = 0;
        if (a0lVar2 == null) {
            a0l a0lVar3 = new a0l(this, (u8l) this.t, b);
            this.w = a0lVar3;
            a0lVar2 = a0lVar3;
        }
        if (!a0lVar2.c()) {
            a0l a0lVar4 = (a0l) this.w;
            if (a0lVar4 == null) {
                a0l a0lVar5 = new a0l(this, (u8l) this.t, b);
                this.w = a0lVar5;
                a0lVar4 = a0lVar5;
            }
            a0lVar4.b(5000L);
        }
    }

    public final void l() {
        ((u8l) this.t).P();
        synchronized (this) {
            a0l a0lVar = (a0l) this.w;
            if (a0lVar != null) {
                a0lVar.d();
            }
            HashMap map = (HashMap) this.u;
            if (map.isEmpty()) {
                ((HashMap) this.v).clear();
                return;
            }
            u8l u8lVar = (u8l) this.t;
            boolean zJ0 = ((f4l) u8lVar.q).v.j0(null, z0l.k1);
            ArrayList arrayList = new ArrayList();
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                Map map2 = zJ0 ? (Map) ((HashMap) this.v).get(str) : null;
                for (Map.Entry entry2 : ((Map) entry.getValue()).entrySet()) {
                    String str2 = (String) entry2.getKey();
                    int iIntValue = ((Integer) entry2.getValue()).intValue();
                    if (zJ0) {
                        long jLongValue = 0;
                        if (map2 != null && map2.containsKey(str2)) {
                            jLongValue = ((Long) map2.get(str2)).longValue();
                        }
                        arrayList.add(new msk(iIntValue, jLongValue, str, str2));
                    } else {
                        arrayList.add(new msk(iIntValue, 0L, str, str2));
                    }
                }
            }
            map.clear();
            ((HashMap) this.v).clear();
            this.q = 0;
            ((f4l) u8lVar.q).o().s0(arrayList);
        }
    }

    /* JADX WARN: Not initialized variable reg: 1, insn: 0x000f: MONITOR_EXIT (r1 I:??[OBJECT, ARRAY]) A[Catch: all -> 0x0011, TRY_ENTER, TRY_LEAVE] (LINE:16), block:B:11:0x000f */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public final synchronized void m(String str, long j) {
        Object obj;
        try {
            k(1, j, "execution_time_millis", str);
        } catch (Throwable th) {
            throw th;
        }
    }

    public pq0(u8l u8lVar) {
        this.u = new HashMap();
        this.v = new HashMap();
        this.q = 0;
        this.t = u8lVar;
    }

    public pq0(int i, float f, w81 w81Var, float[] fArr, ztk ztkVar) {
        w81Var.getClass();
        fArr.getClass();
        this.q = i;
        this.t = ztkVar;
        this.u = new fb9(i, f, vua.f, false, 8);
        this.v = new ztk(w81Var);
        this.w = new e17(fArr, i, w81Var);
    }
}
