package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class ywi extends zwi implements Iterable, zc7 {
    public final List A;
    public final ArrayList B;
    public final String q;
    public final float t;
    public final float u;
    public final float v;
    public final float w;
    public final float x;
    public final float y;
    public final float z;

    public ywi(String str, float f, float f2, float f3, float f4, float f5, float f6, float f7, List list, ArrayList arrayList) {
        this.q = str;
        this.t = f;
        this.u = f2;
        this.v = f3;
        this.w = f4;
        this.x = f5;
        this.y = f6;
        this.z = f7;
        this.A = list;
        this.B = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof ywi)) {
            return false;
        }
        ywi ywiVar = (ywi) obj;
        return e77.i(this.q, ywiVar.q) && this.t == ywiVar.t && this.u == ywiVar.u && this.v == ywiVar.v && this.w == ywiVar.w && this.x == ywiVar.x && this.y == ywiVar.y && this.z == ywiVar.z && e77.i(this.A, ywiVar.A) && this.B.equals(ywiVar.B);
    }

    public final int hashCode() {
        return this.B.hashCode() + bjb.f(fk2.b(this.z, fk2.b(this.y, fk2.b(this.x, fk2.b(this.w, fk2.b(this.v, fk2.b(this.u, fk2.b(this.t, this.q.hashCode() * 31, 31), 31), 31), 31), 31), 31), 31), 31, this.A);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new aeb(this);
    }
}
