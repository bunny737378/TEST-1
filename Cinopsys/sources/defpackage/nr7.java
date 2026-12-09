package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class nr7 extends la3 {
    public ArrayList A;
    public Iterator B;
    public za8 C;
    public ArrayList D;
    public byte E;
    public /* synthetic */ Object F;
    public final /* synthetic */ or7 G;
    public int H;
    public String v;
    public ArrayList w;
    public v30 x;
    public ArrayList y;
    public List z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nr7(or7 or7Var, la3 la3Var) {
        super(la3Var);
        this.G = or7Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.F = obj;
        this.H |= Integer.MIN_VALUE;
        return this.G.b(0, this, null);
    }
}
