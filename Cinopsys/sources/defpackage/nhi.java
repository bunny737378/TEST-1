package defpackage;

import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class nhi implements mhi {
    public final Set a;
    public final pr0 b;
    public final rhi c;

    public nhi(Set set, pr0 pr0Var, rhi rhiVar) {
        this.a = set;
        this.b = pr0Var;
        this.c = rhiVar;
    }

    public final bm2 a(String str, bq4 bq4Var, fgi fgiVar) {
        Set set = this.a;
        if (!set.contains(bq4Var)) {
            throw new IllegalArgumentException(String.format("%s is not supported byt this factory. Supported encodings are: %s.", bq4Var, set));
        }
        return new bm2((Object) this.b, (Object) str, (Object) bq4Var, (Object) fgiVar, (Object) this.c, (byte) 19);
    }
}
