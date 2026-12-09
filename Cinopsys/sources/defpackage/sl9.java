package defpackage;

import android.graphics.Typeface;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class sl9 {
    public final nl9 a;
    public final char[] b;
    public final Typeface c;
    public final Object d = new Object();
    public final long[] e;
    public final oki[] f;
    public final int g;
    public final int[] h;
    public final int[] i;
    public final int[] j;
    public final int[] k;

    public sl9(Typeface typeface, nl9 nl9Var) {
        int i;
        int i2;
        this.c = typeface;
        this.a = nl9Var;
        int iA = nl9Var.a(6);
        if (iA != 0) {
            int i3 = iA + nl9Var.q;
            i = ((ByteBuffer) nl9Var.v).getInt(((ByteBuffer) nl9Var.v).getInt(i3) + i3);
        } else {
            i = 0;
        }
        this.b = new char[i << 1];
        this.e = new long[0];
        this.f = new oki[0];
        this.g = 0;
        this.h = new int[0];
        this.i = new int[0];
        this.j = new int[0];
        this.k = new int[0];
        int iA2 = nl9Var.a(6);
        if (iA2 != 0) {
            int i4 = iA2 + nl9Var.q;
            i2 = ((ByteBuffer) nl9Var.v).getInt(((ByteBuffer) nl9Var.v).getInt(i4) + i4);
        } else {
            i2 = 0;
        }
        this.f = new oki[i2];
        this.g = i2;
        ml9 ml9Var = new ml9();
        for (int i5 = 0; i5 < i2; i5++) {
            nl9Var.d(ml9Var, i5);
            int iA3 = ml9Var.a(4);
            Character.toChars(iA3 != 0 ? ((ByteBuffer) ml9Var.v).getInt(iA3 + ml9Var.q) : 0, this.b, i5 << 1);
        }
        if (i2 > 0) {
            qv4 qv4VarA = new sf5(this.a, this.f, this.g).a();
            this.e = (long[]) qv4VarA.q;
            this.h = (int[]) qv4VarA.t;
            this.i = (int[]) qv4VarA.u;
            this.j = (int[]) qv4VarA.v;
            this.k = (int[]) qv4VarA.w;
        }
    }

    public static boolean b(int i) {
        if (i < 128) {
            return i < 64 && ((1 << i) & 287953333581250560L) != 0;
        }
        if (i >= 176 && i <= 8191) {
            return false;
        }
        if (i < 13056 || i > 65535) {
            return (i < 65536 || i > 126975) && i <= 131071;
        }
        return false;
    }

    public final oki a(int i) {
        oki okiVar;
        oki okiVar2 = this.f[i];
        if (okiVar2 != null) {
            return okiVar2;
        }
        synchronized (this.d) {
            okiVar = this.f[i];
            if (okiVar == null) {
                okiVar = new oki(this, i);
                this.f[i] = okiVar;
            }
        }
        return okiVar;
    }
}
