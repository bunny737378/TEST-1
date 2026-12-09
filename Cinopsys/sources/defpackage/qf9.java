package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class qf9 extends ojg implements yt5 {
    public /* synthetic */ List A;
    public /* synthetic */ deb w;
    public /* synthetic */ deb x;
    public /* synthetic */ deb y;
    public /* synthetic */ deb z;

    public qf9(ja3 ja3Var) {
        super(6, ja3Var);
    }

    @Override // defpackage.yt5
    public final Object o(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        qf9 qf9Var = new qf9((ja3) obj6);
        qf9Var.w = (deb) obj;
        qf9Var.x = (deb) obj2;
        qf9Var.y = (deb) obj3;
        qf9Var.z = (deb) obj4;
        qf9Var.A = (List) obj5;
        return qf9Var.x(woi.a);
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        deb debVar = this.w;
        deb debVar2 = this.x;
        deb debVar3 = this.y;
        deb debVar4 = this.z;
        List<jgb> list = this.A;
        d26.N(obj);
        zi8 zi8Var = new zi8();
        for (jgb jgbVar : list) {
            String str = jgbVar.b;
            Integer num = jgbVar.c;
            boolean z = false;
            boolean z2 = str != null && debVar.contains(str);
            boolean z3 = str != null && debVar2.contains(str);
            boolean z4 = num != null && debVar3.contains(num);
            if (str != null && debVar4.contains(str)) {
                z = true;
            }
            reb rebVar = new reb(z2, z3, z4, z);
            if (z2 || z3 || z4 || z) {
                if (str != null) {
                    qgl.S(zi8Var, str, rebVar);
                }
                String str2 = jgbVar.e;
                if (str2 != null) {
                    qgl.S(zi8Var, str2, rebVar);
                }
                if (num != null) {
                    qgl.S(zi8Var, qgl.V(num.intValue()), rebVar);
                }
            }
        }
        Iterator it = debVar.iterator();
        while (it.hasNext()) {
            qgl.S(zi8Var, (String) it.next(), new reb(14));
        }
        Iterator it2 = debVar2.iterator();
        while (it2.hasNext()) {
            qgl.S(zi8Var, (String) it2.next(), new reb(13));
        }
        Iterator it3 = debVar3.iterator();
        while (it3.hasNext()) {
            qgl.S(zi8Var, qgl.V(((Number) it3.next()).intValue()), new reb(11));
        }
        Iterator it4 = debVar4.iterator();
        while (it4.hasNext()) {
            qgl.S(zi8Var, (String) it4.next(), new reb(7));
        }
        return ayc.l0(zi8Var.b());
    }
}
