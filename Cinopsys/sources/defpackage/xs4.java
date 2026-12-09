package defpackage;

import java.lang.annotation.Annotation;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class xs4 implements id7 {
    public final /* synthetic */ byte a = 1;
    public final Object b;
    public Object c;
    public final zj7 d;

    public xs4(String str, Object obj) {
        obj.getClass();
        this.b = obj;
        this.c = mp4.q;
        this.d = e77.H(ip7.t, new f6a((Object) str, (Object) this, (byte) 2));
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                Enum[] enumArr = (Enum[]) obj;
                int iV = jv3Var.v(e());
                if (iV >= 0 && iV < enumArr.length) {
                    return enumArr[iV];
                }
                throw new o9e(iV + " is not among valid " + e().a() + " enum values, values size is " + enumArr.length);
            default:
                jv3Var.getClass();
                i9e i9eVarE = e();
                h13 h13VarC = jv3Var.c(i9eVarE);
                int iK = h13VarC.k(e());
                if (iK != -1) {
                    throw new o9e(bjb.C(iK, "Unexpected index "));
                }
                h13VarC.a(i9eVarE);
                return obj;
        }
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        switch (this.a) {
            case 0:
                Enum r5 = (Enum) obj;
                r5.getClass();
                Enum[] enumArr = (Enum[]) this.b;
                int iT0 = ze0.T0(enumArr, r5);
                if (iT0 != -1) {
                    yp4Var.t(e(), iT0);
                    return;
                }
                StringBuilder sb = new StringBuilder();
                sb.append(r5);
                String strA = e().a();
                String string = Arrays.toString(enumArr);
                string.getClass();
                sb.append(" is not a valid enum ");
                sb.append(strA);
                sb.append(", must be one of ");
                sb.append(string);
                throw new o9e(sb.toString());
            default:
                obj.getClass();
                yp4Var.c(e()).a(e());
                return;
        }
    }

    @Override // defpackage.id7
    public final i9e e() {
        switch (this.a) {
            case 0:
                return (i9e) ((cvg) this.d).getValue();
            default:
                return (i9e) this.d.getValue();
        }
    }

    public final String toString() {
        switch (this.a) {
            case 0:
                return "kotlinx.serialization.internal.EnumSerializer<" + e().a() + '>';
            default:
                return super.toString();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public xs4(String str, Object obj, Annotation[] annotationArr) {
        this(str, obj);
        obj.getClass();
        List listAsList = Arrays.asList(annotationArr);
        listAsList.getClass();
        this.c = listAsList;
    }

    public xs4(String str, Enum[] enumArr) {
        enumArr.getClass();
        this.b = enumArr;
        this.d = new cvg(new tt(this, str, (byte) 11));
    }
}
