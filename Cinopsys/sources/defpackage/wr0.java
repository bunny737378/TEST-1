package defpackage;

import java.util.ArrayList;
import java.util.EnumSet;
import java.util.HashSet;

/* JADX INFO: loaded from: classes3.dex */
public final class wr0 implements p4b {
    @Override // defpackage.p4b
    public final void a(iqh iqhVar) {
        zr0 zr0Var = new zr0();
        EnumSet.allOf(yv7.class);
        yv7 yv7Var = yv7.q;
        yv7 yv7Var2 = yv7.t;
        EnumSet enumSetOf = EnumSet.of(yv7Var, yv7Var2);
        if (enumSetOf == null) {
            vbd.s("linkTypes must not be null");
            return;
        }
        HashSet hashSet = new HashSet(enumSetOf);
        zr0Var.a = new w1(hashSet.contains(yv7Var) ? new okb((byte) 28) : null, hashSet.contains(yv7.u) ? new j7k() : null, hashSet.contains(yv7Var2) ? new ae0((byte) 24) : null, (byte) 12);
        ((ArrayList) iqhVar.e).add(zr0Var);
    }
}
