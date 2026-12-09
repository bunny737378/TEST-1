package defpackage;

import android.view.KeyEvent;

/* JADX INFO: loaded from: classes2.dex */
public final class h93 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ hc3 t;
    public final /* synthetic */ e4a u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;
    public final /* synthetic */ Object y;

    public h93(sj5 sj5Var, go goVar, gt5 gt5Var, hc3 hc3Var, c3a c3aVar, e4a e4aVar) {
        this.q = (byte) 2;
        this.x = sj5Var;
        this.y = goVar;
        this.v = gt5Var;
        this.t = hc3Var;
        this.w = c3aVar;
        this.u = e4aVar;
    }

    /* JADX WARN: Code duplicated, block: B:73:0x01c0  */
    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        e4a e4aVar = this.u;
        Object obj2 = this.w;
        hc3 hc3Var = this.t;
        Object obj3 = this.v;
        int i = 0;
        ja3 ja3Var = null;
        Object obj4 = this.y;
        Object obj5 = this.x;
        byte b2 = 1;
        switch (b) {
            case 0:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                if (zBooleanValue || ((l93) e4aVar.getValue()).b.size() > 1) {
                    ((p93) obj5).e(new b93((x73) obj4, zBooleanValue));
                } else {
                    i53.A(hc3Var, null, null, new g93((cyf) obj3, (String) obj2, null, (byte) 0), 3);
                }
                return woiVar;
            case 1:
                boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                if (zBooleanValue2) {
                    ((n6d) obj5).e(new d6d((uc) obj4, zBooleanValue2));
                } else {
                    k6d k6dVar = (k6d) e4aVar.getValue();
                    mx6<uc> mx6Var = k6dVar.a;
                    if (mx6Var == null || !mx6Var.isEmpty()) {
                        for (uc ucVar : mx6Var) {
                            if (!k6dVar.b.contains(ucVar) && !k6dVar.c.contains(ucVar) && (i = i + 1) < 0) {
                                bn1.a0();
                                throw null;
                            }
                        }
                    }
                    if (i <= 1) {
                        i53.A(hc3Var, null, null, new g93((cyf) obj3, (String) obj2, null, (byte) 4), 3);
                    } else {
                        ((n6d) obj5).e(new d6d((uc) obj4, zBooleanValue2));
                    }
                }
                return woiVar;
            default:
                KeyEvent keyEvent = ((od7) obj).a;
                sj5 sj5Var = (sj5) obj5;
                go goVar = (go) obj4;
                if (gq4.X(keyEvent) == 2) {
                    if (cs4.B(((long) keyEvent.getKeyCode()) << 32, 85899345920L) || cs4.B(((long) keyEvent.getKeyCode()) << 32, -4294967304589934592L) || cs4.B(((long) keyEvent.getKeyCode()) << 32, 94489280512L) || cs4.B(((long) keyEvent.getKeyCode()) << 32, -4294967313179869184L)) {
                        ((uj5) sj5Var).h(1, true);
                        return Boolean.TRUE;
                    }
                    if (cs4.B(((long) keyEvent.getKeyCode()) << 32, 81604378624L) || cs4.B(((long) keyEvent.getKeyCode()) << 32, -4294967300294967296L) || cs4.B(((long) keyEvent.getKeyCode()) << 32, 90194313216L) || cs4.B(((long) keyEvent.getKeyCode()) << 32, -4294967308884901888L)) {
                        ((uj5) sj5Var).h(2, true);
                        return Boolean.TRUE;
                    }
                    if (cs4.B(((long) keyEvent.getKeyCode()) << 32, 261993005056L)) {
                        if (keyEvent.isShiftPressed()) {
                            goVar.o(false);
                            if (goVar.q.f() == 0) {
                                ck5.b(goVar.x);
                            } else {
                                ck5.b(goVar.y);
                            }
                        } else {
                            rah rahVar = goVar.q;
                            ck5 ck5Var = goVar.y;
                            if (rahVar.f() == 0) {
                                ck5.b(ck5Var);
                            } else if (goVar.q.q) {
                                ck5.b(ck5Var);
                                ((uj5) sj5Var).h(1, true);
                            } else {
                                ck5.b(goVar.z);
                            }
                        }
                        return Boolean.TRUE;
                    }
                }
                if (gq4.X(keyEvent) == 1) {
                    long keyCode = ((long) keyEvent.getKeyCode()) << 32;
                    if (cs4.B(keyCode, 98784247808L) || cs4.B(keyCode, 283467841536L) || cs4.B(keyCode, 687194767360L) || cs4.B(keyCode, 266287972352L)) {
                        ((gt5) obj3).j(Boolean.FALSE);
                        i53.A(hc3Var, null, null, new vg4((c3a) obj2, e4aVar, ja3Var, b2), 3);
                        return Boolean.TRUE;
                    }
                }
                return Boolean.FALSE;
        }
    }

    public /* synthetic */ h93(hc3 hc3Var, pzi pziVar, Enum r3, e4a e4aVar, cyf cyfVar, String str, byte b) {
        this.q = b;
        this.t = hc3Var;
        this.x = pziVar;
        this.y = r3;
        this.u = e4aVar;
        this.v = cyfVar;
        this.w = str;
    }
}
