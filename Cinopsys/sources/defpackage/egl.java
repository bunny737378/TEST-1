package defpackage;

import java.util.UUID;

/* JADX INFO: loaded from: classes2.dex */
public final class egl extends ufl {
    public static final egl y;
    public final hgl x;

    static {
        UUID uuidRandomUUID = UUID.randomUUID();
        y = new egl("<skip trace>", uuidRandomUUID, ufl.c(uuidRandomUUID), ggl.e, agl.c());
    }

    public egl(String str, UUID uuid, String str2, hgl hglVar, mgl mglVar) {
        super(str, uuid, str2, mglVar);
        qgl.q(hglVar.c);
        this.x = hglVar;
    }

    @Override // defpackage.ufl
    public final hgl g() {
        hgl hglVar = ggl.e;
        hgl hglVar2 = this.x;
        hglVar2.getClass();
        hgl hglVar3 = ggl.e;
        if (hglVar2 == hglVar3) {
            return hglVar;
        }
        hglVar.getClass();
        if (hglVar == hglVar3) {
            return hglVar2;
        }
        rx6<hgl> rx6VarO = rx6.o(2, hglVar2, hglVar);
        if (rx6VarO.isEmpty()) {
            return hglVar3;
        }
        if (rx6VarO.size() == 1) {
            return (hgl) rx6VarO.iterator().next();
        }
        int i = 0;
        for (hgl hglVar4 : rx6VarO) {
            do {
                i += hglVar4.b.u;
                hglVar4 = hglVar4.a;
            } while (hglVar4 != null);
        }
        if (i == 0) {
            return ggl.e;
        }
        rrf rrfVar = new rrf(i);
        for (hgl hglVar5 : rx6VarO) {
            do {
                int i2 = 0;
                while (true) {
                    rrf rrfVar2 = hglVar5.b;
                    if (i2 >= rrfVar2.u) {
                        break;
                    }
                    qgl.o(rrfVar2.f(i2), "Duplicate bindings: %s", rrfVar.put((fgl) rrfVar2.f(i2), rrfVar2.j(i2)) == null);
                    i2++;
                }
                hglVar5 = hglVar5.a;
            } while (hglVar5 != null);
        }
        return new ggl(null, rrfVar).a();
    }
}
