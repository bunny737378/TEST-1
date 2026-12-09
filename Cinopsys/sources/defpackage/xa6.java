package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class xa6 extends u {
    public final /* synthetic */ byte a;
    public final aj1 b;
    public final Object c;

    public xa6() {
        this.a = (byte) 1;
        this.b = new jz6();
        this.c = new ArrayList();
    }

    @Override // defpackage.u
    public final void a(v1g v1gVar) {
        switch (this.a) {
            case 1:
                ((ArrayList) this.c).add(v1gVar.a);
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0033 A[LOOP:1: B:12:0x002f->B:14:0x0033, LOOP_END] */
    @Override // defpackage.u
    public final void e() {
        int i;
        StringBuilder sb;
        CharSequence charSequence;
        switch (this.a) {
            case 1:
                ArrayList arrayList = (ArrayList) this.c;
                int size = arrayList.size();
                do {
                    size--;
                    if (size >= 0) {
                        charSequence = (CharSequence) arrayList.get(size);
                    }
                    sb = new StringBuilder();
                    for (i = 0; i < size + 1; i++) {
                        sb.append((CharSequence) arrayList.get(i));
                        sb.append('\n');
                    }
                    ((jz6) this.b).g = sb.toString();
                    break;
                } while (jz1.R(0, charSequence.length(), charSequence) == charSequence.length());
                sb = new StringBuilder();
                while (i < size + 1) {
                    sb.append((CharSequence) arrayList.get(i));
                    sb.append('\n');
                }
                ((jz6) this.b).g = sb.toString();
                break;
        }
    }

    @Override // defpackage.u
    public final aj1 f() {
        byte b = this.a;
        aj1 aj1Var = this.b;
        switch (b) {
            case 0:
                return (wa6) aj1Var;
            default:
                return (jz6) aj1Var;
        }
    }

    @Override // defpackage.u
    public final void i(v17 v17Var) {
        switch (this.a) {
            case 0:
                v17Var.e((vc0) this.c, (wa6) this.b);
                break;
        }
    }

    @Override // defpackage.u
    public final bj1 j(de4 de4Var) {
        switch (this.a) {
            case 0:
                return null;
            default:
                if (de4Var.h >= 4) {
                    return new bj1(-1, de4Var.d + 4, false);
                }
                if (de4Var.i) {
                    return bj1.a(de4Var.f);
                }
                return null;
        }
    }

    public xa6(int i, vc0 vc0Var) {
        this.a = (byte) 0;
        wa6 wa6Var = new wa6();
        this.b = wa6Var;
        wa6Var.g = i;
        this.c = vc0Var;
    }
}
