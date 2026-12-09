package defpackage;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class oki {
    public static final ThreadLocal d = new ThreadLocal();
    public final int a;
    public final sl9 b;
    public volatile int c = 0;

    public oki(sl9 sl9Var, int i) {
        this.b = sl9Var;
        this.a = i;
    }

    public final ml9 a() {
        ThreadLocal threadLocal = d;
        ml9 ml9Var = (ml9) threadLocal.get();
        if (ml9Var == null) {
            ml9Var = new ml9();
            threadLocal.set(ml9Var);
        }
        this.b.a.d(ml9Var, this.a);
        return ml9Var;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", id:");
        ml9 ml9VarA = a();
        int iA = ml9VarA.a(4);
        sb.append(Integer.toHexString(iA != 0 ? ((ByteBuffer) ml9VarA.v).getInt(iA + ml9VarA.q) : 0));
        sb.append(", codepoints:");
        int iF = a().f();
        for (int i = 0; i < iF; i++) {
            sb.append(Integer.toHexString(a().d(i)));
            sb.append(" ");
        }
        return sb.toString();
    }
}
