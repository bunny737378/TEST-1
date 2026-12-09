package defpackage;

import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.util.Log;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class f2l implements Runnable {
    public final /* synthetic */ byte q = 1;
    public final int t;
    public final String u;
    public final Object v;
    public final Object w;
    public final Object x;
    public final Object y;

    public /* synthetic */ f2l(String str, o2l o2lVar, int i, IOException iOException, byte[] bArr, Map map) {
        this.v = o2lVar;
        this.t = i;
        this.w = iOException;
        this.x = bArr;
        this.u = str;
        this.y = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.q) {
            case 0:
                k2l k2lVar = (k2l) this.y;
                h3l h3lVar = ((f4l) k2lVar.q).w;
                f4l.k(h3lVar);
                if (!h3lVar.t) {
                    Log.println(6, k2lVar.f0(), "Persisted config not initialized. Not logging error/warn");
                    return;
                }
                if (k2lVar.u == 0) {
                    zrk zrkVar = ((f4l) k2lVar.q).v;
                    if (zrkVar.w == null) {
                        synchronized (zrkVar) {
                            if (zrkVar.w == null) {
                                f4l f4lVar = (f4l) zrkVar.q;
                                ApplicationInfo applicationInfo = f4lVar.q.getApplicationInfo();
                                String strF = n50.f();
                                if (applicationInfo != null) {
                                    String str = applicationInfo.processName;
                                    zrkVar.w = Boolean.valueOf(str != null && str.equals(strF));
                                }
                                if (zrkVar.w == null) {
                                    zrkVar.w = Boolean.TRUE;
                                    k2l k2lVar2 = f4lVar.x;
                                    f4l.m(k2lVar2);
                                    k2lVar2.x.a("My process not in the list of running processes");
                                }
                            }
                        }
                    }
                    if (zrkVar.w.booleanValue()) {
                        k2lVar.u = 'C';
                    } else {
                        k2lVar.u = 'c';
                    }
                    break;
                }
                long j = k2lVar.v;
                if (j < 0) {
                    ((f4l) k2lVar.q).v.f0();
                    j = 192000;
                    k2lVar.v = 192000L;
                }
                int i = this.t;
                char c = k2lVar.u;
                String str2 = this.u;
                Object obj = this.v;
                Object obj2 = this.w;
                Object obj3 = this.x;
                char cCharAt = "01VDIWEA?".charAt(i);
                String strG0 = k2l.g0(true, str2, obj, obj2, obj3);
                StringBuilder sb = new StringBuilder(lra.e(String.valueOf(cCharAt).length() + 1, String.valueOf(c).length(), String.valueOf(j).length(), 1) + strG0.length());
                sb.append('2');
                sb.append(cCharAt);
                sb.append(c);
                sb.append(j);
                sb.append(':');
                sb.append(strG0);
                String string = sb.toString();
                if (string.length() > 1024) {
                    string = str2.substring(0, 1024);
                }
                a2l a2lVar = h3lVar.w;
                if (a2lVar != null) {
                    h3l h3lVar2 = (h3l) a2lVar.t;
                    h3lVar2.P();
                    if (((h3l) a2lVar.t).e0().getLong("health_monitor:start", 0L) == 0) {
                        a2lVar.a();
                    }
                    long j2 = h3lVar2.e0().getLong("health_monitor:count", 0L);
                    if (j2 <= 0) {
                        SharedPreferences.Editor editorEdit = h3lVar2.e0().edit();
                        editorEdit.putString("health_monitor:value", string);
                        editorEdit.putLong("health_monitor:count", 1L);
                        editorEdit.apply();
                        return;
                    }
                    gcl gclVar = ((f4l) h3lVar2.q).A;
                    f4l.k(gclVar);
                    long jNextLong = gclVar.d1().nextLong() & Long.MAX_VALUE;
                    long j3 = j2 + 1;
                    long j4 = Long.MAX_VALUE / j3;
                    SharedPreferences.Editor editorEdit2 = h3lVar2.e0().edit();
                    if (jNextLong < j4) {
                        editorEdit2.putString("health_monitor:value", string);
                    }
                    editorEdit2.putLong("health_monitor:count", j3);
                    editorEdit2.apply();
                    return;
                }
                return;
            default:
                ((o2l) this.v).c(this.u, this.t, (IOException) this.w, (byte[]) this.x, (Map) this.y);
                return;
        }
    }

    public f2l(k2l k2lVar, int i, String str, Object obj, Object obj2, Object obj3) {
        this.t = i;
        this.u = str;
        this.v = obj;
        this.w = obj2;
        this.x = obj3;
        this.y = k2lVar;
    }
}
