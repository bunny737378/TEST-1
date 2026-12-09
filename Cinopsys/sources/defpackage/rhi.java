package defpackage;

import android.content.Context;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class rhi {
    public static volatile wm3 e;
    public final evg a;
    public final evg b;
    public final by3 c;
    public final tq0 d;

    public rhi(evg evgVar, evg evgVar2, by3 by3Var, tq0 tq0Var, gy0 gy0Var) {
        this.a = evgVar;
        this.b = evgVar2;
        this.c = by3Var;
        this.d = tq0Var;
        ((Executor) gy0Var.t).execute(new n0(gy0Var, (byte) 17));
    }

    public static rhi a() {
        wm3 wm3Var = e;
        if (wm3Var != null) {
            return (rhi) wm3Var.x.get();
        }
        ds.r("Not initialized!");
        return null;
    }

    public static void b(Context context) {
        if (e == null) {
            synchronized (rhi.class) {
                if (e == null) {
                    bv bvVar = new bv();
                    context.getClass();
                    bvVar.q = context;
                    e = bvVar.a();
                }
            }
        }
    }

    public final nhi c(bu1 bu1Var) {
        byte[] bytes;
        Set setUnmodifiableSet = bu1Var != null ? Collections.unmodifiableSet(bu1.d) : Collections.singleton(new bq4("proto"));
        ai2 ai2VarA = pr0.a();
        bu1Var.getClass();
        ai2VarA.t = "cct";
        String str = bu1Var.a;
        String str2 = bu1Var.b;
        if (str2 == null && str == null) {
            bytes = null;
        } else {
            if (str2 == null) {
                str2 = "";
            }
            bytes = cg5.n("1$", str, "\\", str2).getBytes(Charset.forName("UTF-8"));
        }
        ai2VarA.u = bytes;
        return new nhi(setUnmodifiableSet, ai2VarA.p(), this);
    }
}
