package defpackage;

import android.graphics.RectF;
import android.text.Layout;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class u4h {
    public final t4h a;
    public final q1a b;
    public final long c;
    public final float d;
    public final float e;
    public final ArrayList f;

    public u4h(t4h t4hVar, q1a q1aVar, long j) {
        this.a = t4hVar;
        this.b = q1aVar;
        this.c = j;
        ArrayList arrayList = q1aVar.h;
        float fC = 0.0f;
        this.d = arrayList.isEmpty() ? 0.0f : ((o3b) arrayList.get(0)).a.c(0);
        if (!arrayList.isEmpty()) {
            o3b o3bVar = (o3b) ql2.S0(arrayList);
            zv zvVar = o3bVar.a;
            fC = zvVar.c(zvVar.d.g - 1) + o3bVar.f;
        }
        this.e = fC;
        this.f = q1aVar.g;
    }

    public final xad a(int i) {
        q1a q1aVar = this.b;
        q1aVar.k(i);
        int length = ((b40) q1aVar.a.t).t.length();
        ArrayList arrayList = q1aVar.h;
        o3b o3bVar = (o3b) arrayList.get(i == length ? arrayList.size() - 1 : d26.u(i, arrayList));
        return o3bVar.a.d.f.isRtlCharAt(o3bVar.c(i)) ? xad.t : xad.q;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x009f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:23:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:24:0x00ab  */
    public final b1d b(int i) {
        float fI;
        float fI2;
        float fH;
        float fH2;
        q1a q1aVar = this.b;
        q1aVar.j(i);
        ArrayList arrayList = q1aVar.h;
        if (i >= ((o3b) ql2.S0(arrayList)).c) {
            o3b o3bVar = (o3b) ql2.S0(arrayList);
            return o3bVar.a(o3bVar.a.b(o3bVar.c - o3bVar.b));
        }
        o3b o3bVar2 = (o3b) arrayList.get(d26.u(i, arrayList));
        zv zvVar = o3bVar2.a;
        int iC = o3bVar2.c(i);
        CharSequence charSequence = zvVar.e;
        if (iC < 0 || iC >= charSequence.length()) {
            k17.a("offset(" + iC + ") is out of bounds [0," + charSequence.length() + ")");
        }
        s4h s4hVar = zvVar.d;
        int iF = s4hVar.f(iC);
        float fG = s4hVar.g(iF);
        float fD = s4hVar.d(iF);
        Layout layout = s4hVar.f;
        boolean z = layout.getParagraphDirection(iF) == 1;
        boolean zIsRtlCharAt = layout.isRtlCharAt(iC);
        if (z) {
            if (zIsRtlCharAt) {
                if (zIsRtlCharAt) {
                    fH = s4hVar.i(iC, false);
                    fH2 = s4hVar.i(iC + 1, true);
                } else if (zIsRtlCharAt) {
                    fH = s4hVar.h(iC, false);
                    fH2 = s4hVar.h(iC + 1, true);
                } else {
                    fI = s4hVar.i(iC, false);
                    fI2 = s4hVar.i(iC + 1, true);
                }
                float f = fH;
                fI = fH2;
                fI2 = f;
            } else {
                fI = s4hVar.h(iC, false);
                fI2 = s4hVar.h(iC + 1, true);
            }
        } else if (zIsRtlCharAt) {
            fH = s4hVar.h(iC, false);
            fH2 = s4hVar.h(iC + 1, true);
            float f2 = fH;
            fI = fH2;
            fI2 = f2;
        } else {
            fI = s4hVar.i(iC, false);
            fI2 = s4hVar.i(iC + 1, true);
        }
        RectF rectF = new RectF(fI, fG, fI2, fD);
        boolean z2 = zvVar.g;
        float f3 = rectF.left;
        return o3bVar2.a(z2 ? new b1d(f3, 0.0f, rectF.right, zvVar.f) : new b1d(f3, rectF.top, rectF.right, rectF.bottom));
    }

    public final b1d c(int i) {
        q1a q1aVar = this.b;
        q1aVar.k(i);
        int length = ((b40) q1aVar.a.t).t.length();
        ArrayList arrayList = q1aVar.h;
        o3b o3bVar = (o3b) arrayList.get(i == length ? arrayList.size() - 1 : d26.u(i, arrayList));
        return o3bVar.a(o3bVar.a.b(o3bVar.c(i)));
    }

    public final boolean d() {
        q1a q1aVar = this.b;
        return q1aVar.c || ((float) ((int) (this.c & 4294967295L))) < q1aVar.e;
    }

    public final boolean e() {
        return ((float) ((int) (this.c >> 32))) < this.b.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof u4h) {
            u4h u4hVar = (u4h) obj;
            if (this.a.equals(u4hVar.a) && this.b == u4hVar.b && a57.b(this.c, u4hVar.c) && this.d == u4hVar.d && this.e == u4hVar.e && this.f.equals(u4hVar.f)) {
                return true;
            }
        }
        return false;
    }

    public final boolean f() {
        return e() || d();
    }

    public final float g(int i, boolean z) {
        q1a q1aVar = this.b;
        q1aVar.k(i);
        int length = ((b40) q1aVar.a.t).t.length();
        ArrayList arrayList = q1aVar.h;
        o3b o3bVar = (o3b) arrayList.get(i == length ? arrayList.size() - 1 : d26.u(i, arrayList));
        zv zvVar = o3bVar.a;
        int iC = o3bVar.c(i);
        s4h s4hVar = zvVar.d;
        return z ? s4hVar.h(iC, false) : s4hVar.i(iC, false);
    }

    public final float h(int i) {
        q1a q1aVar = this.b;
        q1aVar.l(i);
        ArrayList arrayList = q1aVar.h;
        o3b o3bVar = (o3b) arrayList.get(d26.v(i, arrayList));
        zv zvVar = o3bVar.a;
        int i2 = i - o3bVar.d;
        s4h s4hVar = zvVar.d;
        return s4hVar.f.getLineLeft(i2) + (i2 == s4hVar.g + (-1) ? s4hVar.j : 0.0f);
    }

    public final int hashCode() {
        return this.f.hashCode() + fk2.b(this.e, fk2.b(this.d, bjb.d((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31, this.c), 31), 31);
    }

    public final float i(int i) {
        q1a q1aVar = this.b;
        q1aVar.l(i);
        ArrayList arrayList = q1aVar.h;
        o3b o3bVar = (o3b) arrayList.get(d26.v(i, arrayList));
        zv zvVar = o3bVar.a;
        int i2 = i - o3bVar.d;
        s4h s4hVar = zvVar.d;
        return s4hVar.f.getLineRight(i2) + (i2 == s4hVar.g + (-1) ? s4hVar.k : 0.0f);
    }

    public final int j(int i) {
        q1a q1aVar = this.b;
        q1aVar.l(i);
        ArrayList arrayList = q1aVar.h;
        o3b o3bVar = (o3b) arrayList.get(d26.v(i, arrayList));
        zv zvVar = o3bVar.a;
        return zvVar.d.f.getLineStart(i - o3bVar.d) + o3bVar.b;
    }

    public final xad k(int i) {
        q1a q1aVar = this.b;
        q1aVar.k(i);
        int length = ((b40) q1aVar.a.t).t.length();
        ArrayList arrayList = q1aVar.h;
        o3b o3bVar = (o3b) arrayList.get(i == length ? arrayList.size() - 1 : d26.u(i, arrayList));
        zv zvVar = o3bVar.a;
        int iC = o3bVar.c(i);
        s4h s4hVar = zvVar.d;
        return s4hVar.f.getParagraphDirection(s4hVar.f(iC)) == 1 ? xad.q : xad.t;
    }

    public final ew l(int i, int i2) {
        q1a q1aVar = this.b;
        b40 b40Var = (b40) q1aVar.a.t;
        if (i < 0 || i > i2 || i2 > b40Var.t.length()) {
            int length = b40Var.t.length();
            StringBuilder sbS = cg5.s(i, i2, "Start(", ") or End(", ") is out of range [0..");
            sbS.append(length);
            sbS.append("), or start > end!");
            k17.a(sbS.toString());
        }
        if (i == i2) {
            return hw.a();
        }
        ew ewVarA = hw.a();
        d26.x(q1aVar.h, ual.c(i, i2), new mg7((byte) 1, i, i2, ewVarA));
        return ewVarA;
    }

    public final long m(int i) {
        q1a q1aVar = this.b;
        q1aVar.k(i);
        int length = ((b40) q1aVar.a.t).t.length();
        ArrayList arrayList = q1aVar.h;
        o3b o3bVar = (o3b) arrayList.get(i == length ? arrayList.size() - 1 : d26.u(i, arrayList));
        zv zvVar = o3bVar.a;
        int iC = o3bVar.c(i);
        u80 u80VarJ = zvVar.d.j();
        return o3bVar.b(ual.c(qsh.q(u80VarJ, iC), qsh.p(u80VarJ, iC)), false);
    }

    public final boolean n(int i) {
        q1a q1aVar = this.b;
        q1aVar.l(i);
        ArrayList arrayList = q1aVar.h;
        o3b o3bVar = (o3b) arrayList.get(d26.v(i, arrayList));
        zv zvVar = o3bVar.a;
        int i2 = i - o3bVar.d;
        Layout layout = zvVar.d.f;
        ThreadLocal threadLocal = x4h.a;
        return layout.getEllipsisCount(i2) > 0;
    }

    public final String toString() {
        return "TextLayoutResult(layoutInput=" + this.a + ", multiParagraph=" + this.b + ", size=" + a57.c(this.c) + ", firstBaseline=" + this.d + ", lastBaseline=" + this.e + ", placeholderRects=" + this.f + ")";
    }
}
