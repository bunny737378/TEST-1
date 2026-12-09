package defpackage;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes.dex */
public abstract class ink {
    protected transient int zza;

    public final byte[] a() {
        try {
            int iC = ((gok) this).c(null);
            if (iC == 0) {
                return qok.a;
            }
            byte[] bArr = new byte[iC];
            rnk rnkVar = new rnk(iC, bArr);
            ((gok) this).f(rnkVar);
            if (rnkVar.b0() > 0) {
                throw new IllegalStateException("Did not write as much data as expected.");
            }
            if (rnkVar.b0() >= 0) {
                return bArr;
            }
            throw new IllegalStateException("Wrote more data than expected.");
        } catch (IOException e) {
            String name = getClass().getName();
            StringBuilder sb = new StringBuilder(name.length() + 72);
            tb2.A(sb, "Serializing ", name, " to a ", "byte array");
            sb.append(" threw an IOException (should never happen).");
            fn2.h(sb.toString(), e);
            return null;
        }
    }

    public final void b(OutputStream outputStream) throws IOException {
        gok gokVar = (gok) this;
        int iC = gokVar.c(null);
        if (iC > 4096) {
            iC = 4096;
        }
        ynk ynkVar = new ynk(outputStream, iC);
        gokVar.f(ynkVar);
        ynkVar.g0();
    }

    public abstract int c(mpk mpkVar);
}
