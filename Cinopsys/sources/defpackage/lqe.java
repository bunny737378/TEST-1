package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class lqe {
    public final loe a;
    public int c;
    public foe f;
    public int h;
    public final f4b b = tl8.B(tba.a);
    public final c4b d = new c4b(0);
    public e5g e = e5g.q;
    public final c4b g = new c4b(0);

    public lqe(loe loeVar) {
        this.a = loeVar;
    }

    public final kqe a() {
        return (kqe) this.b.getValue();
    }

    public final void b() {
        foe foeVar;
        Object obj;
        List listB = this.a.b();
        int size = listB.size();
        int i = 0;
        while (true) {
            foeVar = null;
            if (i >= size) {
                obj = null;
                break;
            }
            obj = listB.get(i);
            if (((moe) obj).k()) {
                break;
            } else {
                i++;
            }
        }
        moe moeVar = (moe) obj;
        if (moeVar != null) {
            foeVar = moeVar.G;
        } else if (this.f == null) {
            return;
        }
        if (e77.i(foeVar, this.f)) {
            return;
        }
        this.g.i(this.h + 1);
    }

    public final void c() {
        Object obj;
        Object obj2;
        kqe kqeVarA;
        c4b c4bVar = this.d;
        int iH = c4bVar.h();
        int i = this.c;
        int i2 = 0;
        loe loeVar = this.a;
        if (iH != i) {
            this.c = c4bVar.h();
            int iOrdinal = this.e.ordinal();
            if (iOrdinal == 0) {
                kqeVarA = a();
            } else if (iOrdinal != 1) {
                kqeVarA = tba.a;
                if (iOrdinal == 2) {
                    List listB = loeVar.b();
                    int size = listB.size();
                    int i3 = 0;
                    while (true) {
                        if (i3 >= size) {
                            kqeVarA = a().h();
                            break;
                        } else if (e77.i(((moe) listB.get(i3)).G, this.f)) {
                            break;
                        } else {
                            i3++;
                        }
                    }
                } else if (iOrdinal != 3) {
                    qp3.c();
                    return;
                }
            } else {
                kqeVarA = a().g(this.f);
            }
            this.b.setValue(kqeVarA);
            this.e = e5g.q;
        }
        c4b c4bVar2 = this.g;
        if (c4bVar2.h() != this.h) {
            foe foeVar = null;
            if (loeVar.b.b()) {
                List listB2 = loeVar.b();
                int size2 = listB2.size();
                while (true) {
                    if (i2 >= size2) {
                        obj2 = null;
                        break;
                    }
                    obj2 = listB2.get(i2);
                    if (((moe) obj2).k()) {
                        break;
                    } else {
                        i2++;
                    }
                }
                moe moeVar = (moe) obj2;
                if (moeVar != null) {
                    foeVar = moeVar.G;
                }
            } else {
                p3a p3aVar = loeVar.d;
                Object[] objArr = p3aVar.a;
                int i4 = p3aVar.b;
                while (true) {
                    if (i2 >= i4) {
                        obj = null;
                        break;
                    }
                    obj = objArr[i2];
                    if (((moe) obj).k()) {
                        break;
                    } else {
                        i2++;
                    }
                }
                moe moeVar2 = (moe) obj;
                if (moeVar2 != null) {
                    foeVar = moeVar2.G;
                }
            }
            if (!e77.i(foeVar, this.f)) {
                this.f = foeVar;
            }
            this.h = c4bVar2.h();
        }
    }
}
