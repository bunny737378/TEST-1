package defpackage;

import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes2.dex */
public final class np8 extends la3 {
    public ip8 A;
    public int B;
    public boolean C;
    public boolean D;
    public boolean E;
    public /* synthetic */ Object F;
    public final /* synthetic */ sp8 G;
    public int H;
    public ku8 v;
    public e99 w;
    public LinkedHashSet x;
    public jp8 y;
    public Iterator z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public np8(sp8 sp8Var, la3 la3Var) {
        super(la3Var);
        this.G = sp8Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.F = obj;
        this.H |= Integer.MIN_VALUE;
        return this.G.c(this);
    }
}
