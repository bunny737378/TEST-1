package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ud7 {
    public final e1g a;
    public vd7 b;
    public sj5 c;

    public ud7(e1g e1gVar) {
        this.a = e1gVar;
    }

    public final vd7 a() {
        vd7 vd7Var = this.b;
        if (vd7Var != null) {
            return vd7Var;
        }
        e77.X("keyboardActions");
        throw null;
    }

    public final boolean b(int i) {
        gt5 gt5Var;
        e1g e1gVar;
        if (i == 7) {
            gt5Var = a().a;
        } else if (i == 2) {
            gt5Var = a().b;
        } else {
            if (i == 6 || i == 5) {
                a();
            } else if (i == 3) {
                gt5Var = a().c;
            } else if (i == 4) {
                gt5Var = a().d;
            } else if (i != 1 && i != 0) {
                ds.r("invalid ImeAction");
                return false;
            }
            gt5Var = null;
        }
        if (gt5Var != null) {
            gt5Var.j(this);
            return true;
        }
        if (i == 6) {
            sj5 sj5Var = this.c;
            if (sj5Var != null) {
                ((uj5) sj5Var).h(1, true);
                return true;
            }
            e77.X("focusManager");
            throw null;
        }
        if (i != 5) {
            if (i != 7 || (e1gVar = this.a) == null) {
                return false;
            }
            ((e04) e1gVar).a();
            return true;
        }
        sj5 sj5Var2 = this.c;
        if (sj5Var2 != null) {
            ((uj5) sj5Var2).h(2, true);
            return true;
        }
        e77.X("focusManager");
        throw null;
    }
}
