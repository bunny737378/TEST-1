package defpackage;

import android.content.pm.PackageManager;
import android.os.SystemClock;
import android.util.Pair;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.util.HashMap;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final class oal extends bbl {
    public final e3l A;
    public final e3l B;
    public final HashMap v;
    public final e3l w;
    public final e3l x;
    public final e3l y;
    public final e3l z;

    public oal(sbl sblVar) {
        super(sblVar);
        this.v = new HashMap();
        h3l h3lVar = ((f4l) this.q).w;
        f4l.k(h3lVar);
        this.w = new e3l(h3lVar, "last_delete_stale", 0L);
        h3l h3lVar2 = ((f4l) this.q).w;
        f4l.k(h3lVar2);
        this.x = new e3l(h3lVar2, "last_delete_stale_batch", 0L);
        h3l h3lVar3 = ((f4l) this.q).w;
        f4l.k(h3lVar3);
        this.y = new e3l(h3lVar3, "backoff", 0L);
        h3l h3lVar4 = ((f4l) this.q).w;
        f4l.k(h3lVar4);
        this.z = new e3l(h3lVar4, "last_upload", 0L);
        h3l h3lVar5 = ((f4l) this.q).w;
        f4l.k(h3lVar5);
        this.A = new e3l(h3lVar5, "last_upload_attempt", 0L);
        h3l h3lVar6 = ((f4l) this.q).w;
        f4l.k(h3lVar6);
        this.B = new e3l(h3lVar6, "midnight_offset", 0L);
    }

    public final Pair e0(vel velVar, lzk lzkVar) {
        String str = velVar.q;
        ual.m(str);
        return (lzkVar.i(kzk.t) && velVar.F) ? f0(str) : new Pair("", Boolean.FALSE);
    }

    public final Pair f0(String str) {
        hl hlVarA;
        mal malVar;
        P();
        f4l f4lVar = (f4l) this.q;
        xe8 xe8Var = f4lVar.C;
        zrk zrkVar = f4lVar.v;
        xe8Var.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        HashMap map = this.v;
        mal malVar2 = (mal) map.get(str);
        if (malVar2 != null && jElapsedRealtime < malVar2.c) {
            return new Pair(malVar2.a, Boolean.valueOf(malVar2.b));
        }
        long jG0 = zrkVar.g0(str, z0l.b) + jElapsedRealtime;
        try {
            try {
                hlVarA = il.a(f4lVar.q);
            } catch (PackageManager.NameNotFoundException unused) {
                if (malVar2 != null && jElapsedRealtime < malVar2.c + zrkVar.g0(str, z0l.c)) {
                    return new Pair(malVar2.a, Boolean.valueOf(malVar2.b));
                }
                hlVarA = null;
            }
            if (hlVarA == null) {
                return new Pair("00000000-0000-0000-0000-000000000000", Boolean.FALSE);
            }
            String str2 = hlVarA.c;
            malVar = str2 != null ? new mal(jG0, str2, hlVarA.b) : new mal(jG0, "", hlVarA.b);
            map.put(str, malVar);
            return new Pair(malVar.a, Boolean.valueOf(malVar.b));
        } catch (Exception e) {
            k2l k2lVar = f4lVar.x;
            f4l.m(k2lVar);
            k2lVar.E.b("Unable to get advertising id", e);
            malVar = new mal(jG0, "", false);
        }
    }

    public final String g0(vel velVar, lzk lzkVar) {
        P();
        String str = velVar.q;
        ual.m(str);
        if (!lzkVar.i(kzk.t) || !velVar.F) {
            return "";
        }
        String str2 = (String) f0(str).first;
        MessageDigest messageDigestU0 = gcl.u0();
        if (messageDigestU0 == null) {
            return null;
        }
        return String.format(Locale.US, "%032X", new BigInteger(1, messageDigestU0.digest(str2.getBytes())));
    }

    @Override // defpackage.bbl
    public final void d0() {
    }
}
