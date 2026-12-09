package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class qv7 implements Iterator {
    public final CharSequence q;
    public wv7 t = null;
    public int u = 0;
    public int v = 0;
    public final /* synthetic */ w1 w;

    public qv7(w1 w1Var, CharSequence charSequence) {
        this.w = w1Var;
        this.q = charSequence;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        aod aodVar;
        if (this.t == null) {
            CharSequence charSequence = this.q;
            int length = charSequence.length();
            while (true) {
                int i = this.u;
                if (i >= length) {
                    break;
                }
                char cCharAt = charSequence.charAt(i);
                w1 w1Var = this.w;
                if (cCharAt == ':') {
                    aodVar = (okb) w1Var.t;
                } else if (cCharAt == '@') {
                    aodVar = (ae0) w1Var.v;
                } else if (cCharAt != 'w') {
                    w1Var.getClass();
                    aodVar = null;
                } else {
                    aodVar = (j7k) w1Var.u;
                }
                int i2 = this.u;
                if (aodVar != null) {
                    wv7 wv7VarB = aodVar.b(i2, this.v, charSequence);
                    if (wv7VarB != null) {
                        this.t = wv7VarB;
                        int i3 = wv7VarB.u;
                        this.u = i3;
                        this.v = i3;
                        break;
                    }
                    this.u++;
                } else {
                    this.u = i2 + 1;
                }
            }
        }
        return this.t != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            w46.b();
            return null;
        }
        wv7 wv7Var = this.t;
        this.t = null;
        return wv7Var;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("remove");
    }
}
