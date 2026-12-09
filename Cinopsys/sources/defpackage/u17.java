package defpackage;

import android.content.Context;
import java.io.Serializable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class u17 {
    public final boolean a;
    public final boolean b;
    public final Serializable c;

    public /* synthetic */ u17(String str, boolean z, boolean z2) {
        this.c = str;
        this.a = z;
        this.b = z2;
    }

    public final boolean a() {
        return this.b;
    }

    public final qcl b(Context context) {
        return new qcl((String) this.c, this.a, false, new uka(context), false, true, false);
    }

    public u17(ArrayList arrayList, boolean z, boolean z2) {
        this.c = arrayList;
        this.b = z;
        this.a = z2;
    }
}
