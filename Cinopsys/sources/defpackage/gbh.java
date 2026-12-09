package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class gbh implements g8b {
    public static final xah Companion = new xah();
    public static final zj7[] k;
    public final int a;
    public final int b;
    public final int c;
    public final cbh d;
    public final Boolean e;
    public final xsf f;
    public final l1b g;
    public final l1b h;
    public final List i;
    public final List j;

    static {
        neg negVar = new neg((byte) 23);
        ip7 ip7Var = ip7.t;
        k = new zj7[]{null, null, null, null, null, null, null, null, e77.H(ip7Var, negVar), e77.H(ip7Var, new neg((byte) 24))};
    }

    public /* synthetic */ gbh(int i, int i2, int i3, int i4, cbh cbhVar, Boolean bool, xsf xsfVar, l1b l1bVar, l1b l1bVar2, List list, List list2) {
        if (15 != (i & 15)) {
            n7b.c0(i, 15, wah.a.e());
            throw null;
        }
        this.a = i2;
        this.b = i3;
        this.c = i4;
        this.d = cbhVar;
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = bool;
        }
        if ((i & 32) == 0) {
            this.f = new xsf(new jtf(), new mtf());
        } else {
            this.f = xsfVar;
        }
        int i5 = i & 64;
        l1b l1bVar3 = l1b.e;
        if (i5 == 0) {
            l1b.Companion.getClass();
            this.g = l1bVar3;
        } else {
            this.g = l1bVar;
        }
        if ((i & 128) == 0) {
            l1b.Companion.getClass();
            this.h = l1bVar3;
        } else {
            this.h = l1bVar2;
        }
        int i6 = i & 256;
        mp4 mp4Var = mp4.q;
        if (i6 == 0) {
            this.i = mp4Var;
        } else {
            this.i = list;
        }
        if ((i & 512) == 0) {
            this.j = mp4Var;
        } else {
            this.j = list2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gbh)) {
            return false;
        }
        gbh gbhVar = (gbh) obj;
        return this.a == gbhVar.a && this.b == gbhVar.b && this.c == gbhVar.c && this.d == gbhVar.d && e77.i(this.e, gbhVar.e) && e77.i(this.f, gbhVar.f) && e77.i(this.g, gbhVar.g) && e77.i(this.h, gbhVar.h) && e77.i(this.i, gbhVar.i) && e77.i(this.j, gbhVar.j);
    }

    public final int hashCode() {
        int iHashCode = (this.d.hashCode() + (((((this.a * 31) + this.b) * 31) + this.c) * 31)) * 31;
        Boolean bool = this.e;
        return this.j.hashCode() + bjb.f((this.h.hashCode() + ((this.g.hashCode() + ((this.f.hashCode() + ((iHashCode + (bool == null ? 0 : bool.hashCode())) * 31)) * 31)) * 31)) * 31, 31, this.i);
    }

    public final String toString() {
        return "TimelineComponent(itemSpacing=" + this.a + ", textSpacing=" + this.b + ", columnGutter=" + this.c + ", iconAlignment=" + this.d + ", visible=" + this.e + ", size=" + this.f + ", padding=" + this.g + ", margin=" + this.h + ", items=" + this.i + ", overrides=" + this.j + ')';
    }
}
