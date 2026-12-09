package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class qu7 {
    public final mx6 a;
    public final int b;
    public final int c;
    public final mx6 d;
    public final mx6 e;
    public final Integer f;

    public qu7(mx6 mx6Var, int i, int i2, mx6 mx6Var2, mx6 mx6Var3) {
        Object next;
        mx6Var2.getClass();
        mx6Var3.getClass();
        this.a = mx6Var;
        this.b = i;
        this.c = i2;
        this.d = mx6Var2;
        this.e = mx6Var3;
        t47 t47Var = (t47) bn1.E(mx6Var).iterator();
        Integer num = null;
        if (t47Var.u) {
            next = t47Var.next();
            if (t47Var.u) {
                float fFloatValue = ((Number) mx6Var.get(((Number) next).intValue())).floatValue();
                do {
                    Object next2 = t47Var.next();
                    float fFloatValue2 = ((Number) this.a.get(((Number) next2).intValue())).floatValue();
                    if (Float.compare(fFloatValue, fFloatValue2) < 0) {
                        next = next2;
                        fFloatValue = fFloatValue2;
                    }
                } while (t47Var.u);
            }
        } else {
            next = null;
        }
        Integer num2 = (Integer) next;
        if (num2 != null) {
            int iIntValue = num2.intValue();
            if (((Number) this.a.get(iIntValue)).floatValue() > 0.0f && iIntValue != this.c) {
                num = num2;
            }
        }
        this.f = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qu7)) {
            return false;
        }
        qu7 qu7Var = (qu7) obj;
        return this.a.equals(qu7Var.a) && this.b == qu7Var.b && this.c == qu7Var.c && this.d.equals(qu7Var.d) && this.e.equals(qu7Var.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + fk2.d(this.d, bjb.b(this.c, bjb.b(this.b, this.a.hashCode() * 31, 31), 31), 31);
    }

    public final String toString() {
        return "LineContent(values=" + this.a + ", slots=" + this.b + ", current=" + this.c + ", pointLabels=" + this.d + ", ticks=" + this.e + ")";
    }
}
