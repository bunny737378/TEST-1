package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class ppj extends la3 {
    public ArrayList A;
    public /* synthetic */ Object B;
    public final /* synthetic */ gqj C;
    public int D;
    public boolean v;
    public o37 w;
    public o37 x;
    public List y;
    public HashSet z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ppj(gqj gqjVar, la3 la3Var) {
        super(la3Var);
        this.C = gqjVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.B = obj;
        this.D |= Integer.MIN_VALUE;
        return this.C.h(false, this);
    }
}
