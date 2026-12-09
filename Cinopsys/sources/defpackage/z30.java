package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class z30 implements Appendable {
    public final StringBuilder q;
    public final ArrayList t;
    public final ArrayList u;

    public z30(int i) {
        this.q = new StringBuilder(i);
        this.t = new ArrayList();
        this.u = new ArrayList();
    }

    public final void a(f2g f2gVar, int i, int i2) {
        this.u.add(new y30(f2gVar, i, i2, null, 8));
    }

    @Override // java.lang.Appendable
    public final Appendable append(CharSequence charSequence) {
        if (charSequence instanceof b40) {
            c((b40) charSequence);
            return this;
        }
        this.q.append(charSequence);
        return this;
    }

    public final void b(int i, int i2, CharSequence charSequence) {
        boolean z = charSequence instanceof b40;
        StringBuilder sb = this.q;
        if (!z) {
            sb.append(charSequence, i, i2);
            return;
        }
        b40 b40Var = (b40) charSequence;
        int length = sb.length();
        sb.append((CharSequence) b40Var.t, i, i2);
        List listA = c40.a(b40Var, i, i2, null);
        if (listA != null) {
            int size = listA.size();
            for (int i3 = 0; i3 < size; i3++) {
                a40 a40Var = (a40) listA.get(i3);
                this.u.add(new y30(a40Var.b + length, a40Var.c + length, a40Var.a, a40Var.d));
            }
        }
    }

    public final void c(b40 b40Var) {
        StringBuilder sb = this.q;
        int length = sb.length();
        sb.append(b40Var.t);
        List list = b40Var.q;
        if (list != null) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                a40 a40Var = (a40) list.get(i);
                this.u.add(new y30(a40Var.b + length, a40Var.c + length, a40Var.a, a40Var.d));
            }
        }
    }

    public final void d(String str) {
        this.q.append(str);
    }

    public final void e(gt5 gt5Var) {
        ArrayList arrayList = this.u;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            a40 a40Var = (a40) gt5Var.j(((y30) arrayList.get(i)).a(Integer.MIN_VALUE));
            arrayList.set(i, new y30(a40Var.b, a40Var.c, a40Var.a, a40Var.d));
        }
    }

    public final void f() {
        ArrayList arrayList = this.t;
        if (arrayList.isEmpty()) {
            k17.c("Nothing to pop.");
        }
        ((y30) arrayList.remove(arrayList.size() - 1)).c = this.q.length();
    }

    public final void g(int i) {
        ArrayList arrayList = this.t;
        if (i >= arrayList.size()) {
            k17.c(i + " should be less than " + arrayList.size());
        }
        while (arrayList.size() - 1 >= i) {
            f();
        }
    }

    public final int h(String str, String str2) {
        y30 y30Var = new y30(new jcg(str2), this.q.length(), 0, str, 4);
        ArrayList arrayList = this.t;
        arrayList.add(y30Var);
        this.u.add(y30Var);
        return arrayList.size() - 1;
    }

    public final int i(f2g f2gVar) {
        y30 y30Var = new y30(f2gVar, this.q.length(), 0, null, 12);
        ArrayList arrayList = this.t;
        arrayList.add(y30Var);
        this.u.add(y30Var);
        return arrayList.size() - 1;
    }

    public final b40 j() {
        StringBuilder sb = this.q;
        String string = sb.toString();
        ArrayList arrayList = this.u;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            arrayList2.add(((y30) arrayList.get(i)).a(sb.length()));
        }
        return new b40(string, arrayList2);
    }

    @Override // java.lang.Appendable
    public final /* bridge */ /* synthetic */ Appendable append(CharSequence charSequence, int i, int i2) {
        b(i, i2, charSequence);
        return this;
    }

    @Override // java.lang.Appendable
    public final Appendable append(char c) {
        this.q.append(c);
        return this;
    }

    public /* synthetic */ z30() {
        this(16);
    }

    public z30(b40 b40Var) {
        this();
        c(b40Var);
    }
}
