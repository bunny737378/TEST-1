package defpackage;

import java.util.AbstractMap;
import java.util.EnumSet;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public abstract class yv5 extends AbstractMap implements Cloneable {
    public Map t;
    public final jg2 u;

    public yv5(EnumSet enumSet) {
        this.t = ue0.b();
        this.u = jg2.b(getClass(), enumSet.contains(xv5.q));
    }

    @Override // java.util.AbstractMap
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public yv5 clone() {
        try {
            yv5 yv5Var = (yv5) super.clone();
            mn3.b(this, yv5Var);
            yv5Var.t = (Map) mn3.a(this.t);
            return yv5Var;
        } catch (CloneNotSupportedException e) {
            throw new IllegalStateException(e);
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Object put(String str, Object obj) {
        jg2 jg2Var = this.u;
        pa5 pa5VarA = jg2Var.a(str);
        if (pa5VarA != null) {
            Object objA = pa5.a(pa5VarA.b, this);
            pa5VarA.e(this, obj);
            return objA;
        }
        if (jg2Var.a) {
            str = str.toLowerCase(Locale.US);
        }
        return this.t.put(str, obj);
    }

    public void c(String str, Object obj) {
        jg2 jg2Var = this.u;
        pa5 pa5VarA = jg2Var.a(str);
        if (pa5VarA != null) {
            pa5VarA.e(this, obj);
            return;
        }
        if (jg2Var.a) {
            str = str.toLowerCase(Locale.US);
        }
        this.t.put(str, obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        return new wv5(this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof yv5)) {
            yv5 yv5Var = (yv5) obj;
            if (super.equals(yv5Var) && this.u == yv5Var.u) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        String lowerCase = (String) obj;
        jg2 jg2Var = this.u;
        pa5 pa5VarA = jg2Var.a(lowerCase);
        if (pa5VarA != null) {
            return pa5.a(pa5VarA.b, this);
        }
        if (jg2Var.a) {
            lowerCase = lowerCase.toLowerCase(Locale.US);
        }
        return this.t.get(lowerCase);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int hashCode() {
        return Objects.hash(Integer.valueOf(super.hashCode()), this.u);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void putAll(Map map) {
        for (Map.Entry entry : map.entrySet()) {
            c((String) entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        String lowerCase = (String) obj;
        jg2 jg2Var = this.u;
        if (jg2Var.a(lowerCase) != null) {
            vbd.i();
            return null;
        }
        if (jg2Var.a) {
            lowerCase = lowerCase.toLowerCase(Locale.US);
        }
        return this.t.remove(lowerCase);
    }

    @Override // java.util.AbstractMap
    public String toString() {
        StringBuilder sb = new StringBuilder("GenericData{classInfo=");
        sb.append(this.u.c);
        sb.append(", ");
        return tb2.q(sb, super.toString(), "}");
    }

    public yv5() {
        this(EnumSet.noneOf(xv5.class));
    }
}
