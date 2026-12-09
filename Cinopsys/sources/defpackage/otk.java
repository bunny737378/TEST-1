package defpackage;

import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public enum otk {
    t("ADD"),
    u("AND"),
    v("APPLY"),
    w("ASSIGN"),
    x("BITWISE_AND"),
    y("BITWISE_LEFT_SHIFT"),
    z("BITWISE_NOT"),
    A("BITWISE_OR"),
    B("BITWISE_RIGHT_SHIFT"),
    C("BITWISE_UNSIGNED_RIGHT_SHIFT"),
    D("BITWISE_XOR"),
    E("BLOCK"),
    F("BREAK"),
    G("CASE"),
    H("CONST"),
    I("CONTINUE"),
    /* JADX INFO: Fake field, exist only in values array */
    EF2("CONTROL"),
    J("CREATE_ARRAY"),
    K("CREATE_OBJECT"),
    L("DEFAULT"),
    M("DEFINE_FUNCTION"),
    N("DIVIDE"),
    /* JADX INFO: Fake field, exist only in values array */
    EF2("DO"),
    O("EQUALS"),
    P("EXPRESSION_LIST"),
    Q("FN"),
    R("FOR_IN"),
    S("FOR_IN_CONST"),
    T("FOR_IN_LET"),
    U("FOR_LET"),
    V("FOR_OF"),
    W("FOR_OF_CONST"),
    X("FOR_OF_LET"),
    Y("GET"),
    /* JADX INFO: Fake field, exist only in values array */
    EF1("GET_CONTAINER_VARIABLE"),
    Z("GET_INDEX"),
    a0("GET_PROPERTY"),
    b0("GREATER_THAN"),
    c0("GREATER_THAN_EQUALS"),
    d0("IDENTITY_EQUALS"),
    e0("IDENTITY_NOT_EQUALS"),
    f0("IF"),
    g0("LESS_THAN"),
    h0("LESS_THAN_EQUALS"),
    i0("MODULUS"),
    j0("MULTIPLY"),
    k0("NEGATE"),
    l0("NOT"),
    m0("NOT_EQUALS"),
    n0("NULL"),
    o0("OR"),
    /* JADX INFO: Fake field, exist only in values array */
    EF0("PLUS_EQUALS"),
    p0("POST_DECREMENT"),
    q0("POST_INCREMENT"),
    r0("QUOTE"),
    s0("PRE_DECREMENT"),
    t0("PRE_INCREMENT"),
    u0("RETURN"),
    v0("SET_PROPERTY"),
    w0("SUBTRACT"),
    x0("SWITCH"),
    y0("TERNARY"),
    z0("TYPEOF"),
    A0("UNDEFINED"),
    B0("VAR"),
    C0("WHILE");

    public static final HashMap D0 = new HashMap();
    public final byte q;

    static {
        for (otk otkVar : values()) {
            D0.put(Integer.valueOf(otkVar.q), otkVar);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    otk(String str) {
        this.q = i;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.valueOf(this.q).toString();
    }
}
