package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class mpj extends la3 {
    public gpj A;
    public boolean B;
    public int C;
    public /* synthetic */ Object D;
    public final /* synthetic */ gqj E;
    public int F;
    public boolean v;
    public boolean w;
    public Set x;
    public ArrayList y;
    public List z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mpj(gqj gqjVar, la3 la3Var) {
        super(la3Var);
        this.E = gqjVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.D = obj;
        this.F |= Integer.MIN_VALUE;
        return this.E.e(false, this);
    }
}
