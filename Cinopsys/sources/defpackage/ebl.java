package defpackage;

import android.net.Uri;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Random;

/* JADX INFO: loaded from: classes2.dex */
public final class ebl extends wal {
    public HashMap u;
    public String v;
    public final Random w;

    public ebl(sbl sblVar) {
        super(sblVar);
        this.u = null;
        this.v = null;
        this.w = new Random();
    }

    public static final boolean e0(String str) {
        String str2 = (String) z0l.t.a(null);
        if (!TextUtils.isEmpty(str2)) {
            for (String str3 : str2.split(",")) {
                if (str.equalsIgnoreCase(str3.trim())) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x008e, code lost:
    
        if (java.lang.Math.abs(r7.hashCode() % 100) >= r9.K().t()) goto L50;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.dbl b0(java.lang.String r14) {
        /*
            Method dump skipped, instruction units count: 471
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ebl.b0(java.lang.String):dbl");
    }

    public final boolean c0(String str) {
        f4l f4lVar = (f4l) this.q;
        P();
        String str2 = (String) z0l.u.a(null);
        if (TextUtils.isEmpty(str2)) {
            this.u = null;
            this.v = null;
            return false;
        }
        if (b0(str).c == g2l.w) {
            if (!str2.equals(this.v)) {
                P();
                HashMap map = new HashMap();
                for (String str3 : str2.split(",")) {
                    String[] strArrSplit = str3.split(":");
                    if (strArrSplit.length != 2) {
                        k2l k2lVar = f4lVar.x;
                        f4l.m(k2lVar);
                        k2lVar.A.b("[sgtm] Invalid format in sgtmRealtimeAppsList", str3);
                    } else {
                        String strTrim = strArrSplit[0].trim();
                        if (!strTrim.isEmpty()) {
                            try {
                                int i = Integer.parseInt(strArrSplit[1].trim());
                                if (i < 0 || i > 100) {
                                    k2l k2lVar2 = f4lVar.x;
                                    f4l.m(k2lVar2);
                                    k2lVar2.A.b("[sgtm] Percentage out of range in sgtmRealtimeAppsList", str3);
                                } else {
                                    map.put(strTrim, Integer.valueOf(i));
                                }
                            } catch (NumberFormatException unused) {
                                k2l k2lVar3 = f4lVar.x;
                                f4l.m(k2lVar3);
                                k2lVar3.A.b("[sgtm] Failed to parse realtime percentage for app", strTrim);
                            }
                        }
                    }
                }
                this.u = map;
                this.v = str2;
            }
            HashMap map2 = this.u;
            if (map2 != null) {
                Integer num = (Integer) map2.get(str);
                if (num == null) {
                    num = (Integer) this.u.get("*");
                }
                if (num != null && this.w.nextInt(100) < num.intValue()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final String d0(String str) {
        c4l c4lVar = this.t.q;
        sbl.W(c4lVar);
        c4lVar.P();
        c4lVar.f0(str);
        String str2 = (String) c4lVar.E.get(str);
        if (TextUtils.isEmpty(str2)) {
            return (String) z0l.r.a(null);
        }
        Uri uri = Uri.parse((String) z0l.r.a(null));
        Uri.Builder builderBuildUpon = uri.buildUpon();
        String authority = uri.getAuthority();
        StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(authority).length());
        sb.append(str2);
        sb.append('.');
        sb.append(authority);
        builderBuildUpon.authority(sb.toString());
        return builderBuildUpon.build().toString();
    }
}
