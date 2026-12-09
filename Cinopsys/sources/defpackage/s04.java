package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class s04 {
    public final ArrayList a;
    public final char b;
    public final int c;
    public final boolean d;
    public final boolean e;
    public s04 f;
    public s04 g;

    public s04(ArrayList arrayList, char c, boolean z, boolean z2, s04 s04Var) {
        this.a = arrayList;
        this.b = c;
        this.d = z;
        this.e = z2;
        this.f = s04Var;
        this.c = arrayList.size();
    }

    public final List a(int i) {
        ArrayList arrayList = this.a;
        if (i >= 1 && i <= arrayList.size()) {
            return arrayList.subList(0, i);
        }
        ds.i(bjb.i(arrayList.size(), i, "length must be between 1 and ", ", was "));
        return null;
    }

    public final List b(int i) {
        ArrayList arrayList = this.a;
        if (i >= 1 && i <= arrayList.size()) {
            return arrayList.subList(arrayList.size() - i, arrayList.size());
        }
        ds.i(bjb.i(arrayList.size(), i, "length must be between 1 and ", ", was "));
        return null;
    }
}
