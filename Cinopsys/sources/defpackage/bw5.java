package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public class bw5 extends yv5 {
    public er4 v;

    @Override // defpackage.yv5, java.util.AbstractMap
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public bw5 clone() {
        return (bw5) super.clone();
    }

    @Override // defpackage.yv5
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public bw5 c(String str, Object obj) {
        super.c(str, obj);
        return this;
    }

    public final String g() {
        return this.v != null ? er4.q(this, true) : super.toString();
    }

    @Override // defpackage.yv5, java.util.AbstractMap
    public final String toString() {
        if (this.v == null) {
            return super.toString();
        }
        try {
            return er4.q(this, false);
        } catch (IOException e) {
            j8h.a(e);
            throw null;
        }
    }
}
