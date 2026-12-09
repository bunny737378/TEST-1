package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public abstract class dzk {
    protected transient int zza;

    public abstract void a(ij2 ij2Var);

    public final byte[] b() {
        try {
            int iD = d();
            byte[] bArr = new byte[iD];
            ij2 ij2Var = new ij2(bArr, iD, (byte) 1);
            a(ij2Var);
            int i = iD - ij2Var.c;
            if (i > 0) {
                throw new IllegalStateException("Did not write as much data as expected.");
            }
            if (i >= 0) {
                return bArr;
            }
            throw new IllegalStateException("Wrote more data than expected.");
        } catch (IOException e) {
            fn2.h(lra.p("Serializing ", getClass().getName(), " to a byte array threw an IOException (should never happen)."), e);
            return null;
        }
    }

    public abstract int c(x3l x3lVar);

    public abstract int d();
}
