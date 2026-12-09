package defpackage;

import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public final class nzc implements j0j {
    public final View q;

    public nzc(View view) {
        this.q = view;
    }

    public final View a() {
        return this.q;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof nzc) && e77.i(this.q, ((nzc) obj).q);
    }

    public final int hashCode() {
        return (this.q.hashCode() * 31) + 1231;
    }

    public final String toString() {
        return "RealViewSizeResolver(view=" + this.q + ", subtractPadding=true)";
    }
}
