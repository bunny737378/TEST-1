package defpackage;

import java.io.FileInputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class iae implements q9e {
    public final tae q;

    public iae(tae taeVar) {
        taeVar.getClass();
        this.q = taeVar;
    }

    @Override // defpackage.q9e
    public final Object d() {
        return new hae(this.q.a(null), null, null);
    }

    @Override // defpackage.q9e
    public final void f(Object obj, eoi eoiVar) throws IOException {
        eoiVar.q.write(edg.v0(ha7.d.c(hae.Companion.serializer(), (hae) obj)));
    }

    @Override // defpackage.q9e
    public final Object h(FileInputStream fileInputStream) throws rc3 {
        try {
            ga7 ga7Var = ha7.d;
            String strT0 = edg.t0(tl8.J(fileInputStream));
            ga7Var.getClass();
            return (hae) ga7Var.b(hae.Companion.serializer(), strT0);
        } catch (Exception e) {
            throw new rc3("Cannot parse session data", e);
        }
    }
}
