package defpackage;

import android.os.Bundle;
import android.text.TextUtils;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class rsk {
    public final String a;
    public final String b;
    public final String c;
    public final long d;
    public final long e;
    public final long f;
    public final wsk g;

    public rsk(f4l f4lVar, String str, String str2, String str3, long j, long j2, long j3, Bundle bundle) {
        wsk wskVar;
        ual.m(str2);
        ual.m(str3);
        this.a = str2;
        this.b = str3;
        this.c = true == TextUtils.isEmpty(str) ? null : str;
        this.d = j;
        this.e = j2;
        this.f = j3;
        if (j3 != 0 && j3 > j) {
            k2l k2lVar = f4lVar.x;
            f4l.m(k2lVar);
            k2lVar.A.b("Event created with reverse previous/current timestamps. appId", k2l.d0(str2));
        }
        if (bundle == null || bundle.isEmpty()) {
            wskVar = new wsk(new Bundle());
        } else {
            Bundle bundle2 = new Bundle(bundle);
            Iterator<String> it = bundle2.keySet().iterator();
            while (it.hasNext()) {
                String next = it.next();
                if (next == null) {
                    k2l k2lVar2 = f4lVar.x;
                    f4l.m(k2lVar2);
                    k2lVar2.x.a("Param name can't be null");
                    it.remove();
                } else {
                    gcl gclVar = f4lVar.A;
                    f4l.k(gclVar);
                    Object objL0 = gclVar.l0(next, bundle2.get(next));
                    if (objL0 == null) {
                        k2l k2lVar3 = f4lVar.x;
                        f4l.m(k2lVar3);
                        k2lVar3.A.b("Param value can't be null", f4lVar.B.b(next));
                        it.remove();
                    } else {
                        gcl gclVar2 = f4lVar.A;
                        f4l.k(gclVar2);
                        gclVar2.s0(bundle2, next, objL0);
                    }
                }
            }
            wskVar = new wsk(bundle2);
        }
        this.g = wskVar;
    }

    public final rsk a(f4l f4lVar, long j) {
        return new rsk(f4lVar, this.c, this.a, this.b, this.d, this.e, j, this.g);
    }

    public final String toString() {
        String string = this.g.q.toString();
        String str = this.a;
        int length = String.valueOf(str).length();
        String str2 = this.b;
        StringBuilder sb = new StringBuilder(length + 22 + String.valueOf(str2).length() + 10 + string.length() + 1);
        tb2.A(sb, "Event{appId='", str, "', name='", str2);
        sb.append("', params=");
        sb.append(string);
        sb.append('}');
        return sb.toString();
    }

    public rsk(f4l f4lVar, String str, String str2, String str3, long j, long j2, long j3, wsk wskVar) {
        ual.m(str2);
        ual.m(str3);
        this.a = str2;
        this.b = str3;
        this.c = true == TextUtils.isEmpty(str) ? null : str;
        this.d = j;
        this.e = j2;
        this.f = j3;
        if (j3 != 0 && j3 > j) {
            k2l k2lVar = f4lVar.x;
            f4l.m(k2lVar);
            k2lVar.A.c(k2l.d0(str2), k2l.d0(str3), "Event created with reverse previous/current timestamps. appId, name");
        }
        this.g = wskVar;
    }
}
