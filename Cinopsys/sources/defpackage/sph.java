package defpackage;

import android.view.ViewGroup;

/* JADX INFO: loaded from: classes2.dex */
public final class sph extends ViewGroup.MarginLayoutParams {
    public int a;
    public byte b;

    public sph(sph sphVar) {
        super((ViewGroup.MarginLayoutParams) sphVar);
        this.a = 0;
        this.a = sphVar.a;
    }

    public sph(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.a = 0;
    }
}
