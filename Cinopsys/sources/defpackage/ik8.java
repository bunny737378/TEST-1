package defpackage;

import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class ik8 implements u57 {
    public final et5 a;
    public final LinkedHashMap b = new LinkedHashMap();
    public final my0 c;

    public ik8(c3a c3aVar, et5 et5Var) {
        this.a = et5Var;
        this.c = new my0(c3aVar.a, this, (byte) 10);
    }

    @Override // defpackage.u57
    public final rg5 a() {
        return this.c;
    }
}
