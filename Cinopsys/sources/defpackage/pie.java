package defpackage;

import android.graphics.Shader;

/* JADX INFO: loaded from: classes.dex */
public abstract class pie extends xo1 {
    public ehd a;
    public long b = 9205357640488583168L;

    @Override // defpackage.xo1
    public final void a(float f, long j, xv xvVar) {
        ehd ehdVar = this.a;
        if (ehdVar == null || !ysf.a(this.b, j)) {
            if (ysf.c(j)) {
                this.a = null;
                this.b = 9205357640488583168L;
                ehdVar = null;
            } else {
                ehdVar = this.a;
                if (ehdVar == null) {
                    ehdVar = new ehd();
                    this.a = ehdVar;
                }
                ehdVar.q = b(j);
                this.a = ehdVar;
                this.b = j;
            }
        }
        if (!ili.a(xvVar.a(), -72057594037927936L)) {
            xvVar.f(-72057594037927936L);
        }
        if (!e77.i(xvVar.c, ehdVar != null ? (Shader) ehdVar.q : null)) {
            xvVar.j(ehdVar != null ? (Shader) ehdVar.q : null);
        }
        if (xvVar.a.getAlpha() / 255.0f == f) {
            return;
        }
        xvVar.d(f);
    }

    public abstract Shader b(long j);
}
