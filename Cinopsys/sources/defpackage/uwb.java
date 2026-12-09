package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class uwb extends la3 {
    public List A;
    public List B;
    public ArrayList C;
    public Object D;
    public List E;
    public /* synthetic */ Object v;
    public int w;
    public sg5 x;
    public final /* synthetic */ ly0 y;
    public List z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uwb(ly0 ly0Var, ja3 ja3Var) {
        super(ja3Var);
        this.y = ly0Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.v = obj;
        this.w |= Integer.MIN_VALUE;
        return this.y.m(null, this);
    }
}
