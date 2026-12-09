package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class adc extends la3 {
    public Map A;
    public LinkedHashMap B;
    public Iterator C;
    public LinkedHashMap D;
    public String E;
    public int F;
    public /* synthetic */ Object G;
    public final /* synthetic */ yec H;
    public int I;
    public boolean v;
    public boolean w;
    public ea8 x;
    public List y;
    public Map z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public adc(yec yecVar, la3 la3Var) {
        super(la3Var);
        this.H = yecVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.G = obj;
        this.I |= Integer.MIN_VALUE;
        return this.H.r(false, null, false, this);
    }
}
