package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class vpj extends la3 {
    public HashSet A;
    public HashSet B;
    public Object C;
    public ArrayList D;
    public ArrayList E;
    public boolean F;
    public boolean G;
    public int H;
    public /* synthetic */ Object I;
    public final /* synthetic */ gqj J;
    public int K;
    public String v;
    public ArrayList w;
    public List x;
    public LinkedHashMap y;
    public HashSet z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vpj(gqj gqjVar, la3 la3Var) {
        super(la3Var);
        this.J = gqjVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.I = obj;
        this.K |= Integer.MIN_VALUE;
        return this.J.n(this, null, null, false, false);
    }
}
