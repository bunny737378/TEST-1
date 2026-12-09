package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class q85 extends u {
    public final p85 a;
    public final char b;
    public final int c;
    public String d;
    public final StringBuilder e;

    public q85(char c, int i, int i2) {
        p85 p85Var = new p85();
        this.a = p85Var;
        this.e = new StringBuilder();
        this.b = c;
        this.c = i;
        p85Var.g = String.valueOf(c);
        Integer numValueOf = Integer.valueOf(i);
        if (i < 3) {
            ds.i("openingFenceLength needs to be >= 3");
            throw null;
        }
        Integer num = p85Var.i;
        if (num != null && num.intValue() < i) {
            ds.i("fence lengths required to be: closingFenceLength >= openingFenceLength");
            throw null;
        }
        p85Var.h = numValueOf;
        p85Var.j = i2;
    }

    @Override // defpackage.u
    public final void a(v1g v1gVar) {
        String str = this.d;
        CharSequence charSequence = v1gVar.a;
        if (str == null) {
            this.d = charSequence.toString();
            return;
        }
        StringBuilder sb = this.e;
        sb.append(charSequence);
        sb.append('\n');
    }

    @Override // defpackage.u
    public final void e() {
        String strB = ky4.b(this.d.trim());
        p85 p85Var = this.a;
        p85Var.k = strB;
        p85Var.l = this.e.toString();
    }

    @Override // defpackage.u
    public final aj1 f() {
        return this.a;
    }

    @Override // defpackage.u
    public final bj1 j(de4 de4Var) {
        int i = de4Var.f;
        int i2 = de4Var.c;
        CharSequence charSequence = de4Var.a.a;
        int i3 = de4Var.h;
        p85 p85Var = this.a;
        if (i3 < 4 && i < charSequence.length()) {
            int length = charSequence.length();
            for (int i4 = i; i4 < length; i4++) {
                if (charSequence.charAt(i4) != this.b) {
                    length = i4;
                    break;
                }
            }
            int i5 = length - i;
            if (i5 >= this.c && jz1.R(i + i5, charSequence.length(), charSequence) == charSequence.length()) {
                Integer numValueOf = Integer.valueOf(i5);
                if (i5 < 3) {
                    ds.i("closingFenceLength needs to be >= 3");
                    return null;
                }
                Integer num = p85Var.h;
                if (num == null || i5 >= num.intValue()) {
                    p85Var.i = numValueOf;
                    return new bj1(-1, -1, true);
                }
                ds.i("fence lengths required to be: closingFenceLength >= openingFenceLength");
                return null;
            }
        }
        int length2 = charSequence.length();
        for (int i6 = p85Var.j; i6 > 0 && i2 < length2 && charSequence.charAt(i2) == ' '; i6--) {
            i2++;
        }
        return bj1.a(i2);
    }
}
