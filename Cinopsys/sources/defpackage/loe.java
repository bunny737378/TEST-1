package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class loe {
    public final Object a;
    public final eqe b;
    public boolean g;
    public final lqe c = new lqe(this);
    public final p3a d = new p3a();
    public final f4b e = tl8.B(mp4.q);
    public final yz f = new yz(new rma(0), ick.n, (Object) null, 12);
    public final qie h = new qie(this, (byte) 2);

    public loe(Object obj, eqe eqeVar) {
        this.a = obj;
        this.b = eqeVar;
    }

    public final boolean a() {
        lqe lqeVar = this.c;
        return lqeVar.a().b() || lqeVar.a().d() || lqeVar.e == e5g.t;
    }

    public final List b() {
        return (List) this.e.getValue();
    }

    public final void c() {
        if (b().size() > 1) {
            List listB = b();
            int size = listB.size();
            for (int i = 0; i < size; i++) {
                if (((moe) listB.get(i)).f().b()) {
                    return;
                }
            }
        }
        e5g e5gVar = e5g.q;
        lqe lqeVar = this.c;
        lqeVar.e = e5gVar;
        lqeVar.c = lqeVar.d.h();
        lqeVar.b.setValue(tba.a);
    }

    public final void d() {
        ArrayList arrayList = new ArrayList();
        p3a p3aVar = this.d;
        Object[] objArr = p3aVar.a;
        int i = p3aVar.b;
        boolean z = false;
        for (int i2 = 0; i2 < i; i2++) {
            moe moeVar = (moe) objArr[i2];
            if (moeVar.n()) {
                arrayList.add(moeVar);
                if (moeVar.f().b()) {
                    z = true;
                }
            }
        }
        this.e.setValue(arrayList);
        lqe lqeVar = this.c;
        loe loeVar = lqeVar.a;
        c4b c4bVar = lqeVar.d;
        if (loeVar.b().size() > 1 && z) {
            lqeVar.e = e5g.t;
            c4bVar.i(lqeVar.c + 1);
        } else if (!loeVar.b.b()) {
            lqeVar.e = e5g.q;
            lqeVar.c = c4bVar.h();
            lqeVar.b.setValue(tba.a);
        } else if (!z) {
            lqeVar.e = e5g.u;
            c4bVar.i(lqeVar.c + 1);
        }
        lqeVar.b();
        Object[] objArr2 = p3aVar.a;
        int i3 = p3aVar.b;
        for (int i4 = 0; i4 < i3; i4++) {
            ((moe) objArr2[i4]).p();
        }
    }
}
