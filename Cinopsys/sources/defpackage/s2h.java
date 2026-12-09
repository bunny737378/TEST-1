package defpackage;

import android.content.ClipData;
import android.os.Parcel;
import android.text.Annotation;
import android.text.Spanned;
import android.util.Base64;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class s2h extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public byte x;
    public final /* synthetic */ z2h y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s2h(z2h z2hVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = z2hVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                long j = ((rma) obj).a;
                return new s2h(this.y, (ja3) obj2, (byte) 0).x(woiVar);
            default:
                return ((s2h) v((ja3) obj2, (hc3) obj)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        z2h z2hVar = this.y;
        switch (b) {
            case 0:
                return new s2h(z2hVar, ja3Var, (byte) 0);
            default:
                return new s2h(z2hVar, ja3Var, (byte) 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:73:0x0175  */
    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Object di2Var;
        Object b40Var;
        CharSequence text;
        CharSequence charSequence;
        int i;
        int i2;
        b40 b40Var2;
        byte b = this.w;
        jc3 jc3Var = jc3.q;
        z2h z2hVar = this.y;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                byte b2 = this.x;
                if (b2 != 0) {
                    if (b2 == 1) {
                        d26.N(obj);
                    } else {
                        if (b2 != 2) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                    }
                    return woiVar;
                }
                d26.N(obj);
                this.x = (byte) 1;
                if (z2hVar.t(this) == jc3Var) {
                    return jc3Var;
                }
                k3b k3bVarF = z2hVar.f();
                if (k3bVarF != null) {
                    String str = (String) k3bVarF.q;
                    long j = ((h5h) k3bVarF.t).a;
                    tjb tjbVar = z2hVar.i;
                    if (tjbVar != null) {
                        this.x = (byte) 2;
                        Object objE = ((bkb) tjbVar).e(str, j, this);
                        if (objE != jc3Var) {
                            objE = woiVar;
                        }
                        if (objE == jc3Var) {
                            return jc3Var;
                        }
                    }
                }
                return woiVar;
            default:
                byte b3 = this.x;
                if (b3 == 0) {
                    d26.N(obj);
                    fi2 fi2Var = z2hVar.g;
                    if (fi2Var != null) {
                        this.x = (byte) 1;
                        ClipData primaryClip = ((ls) fi2Var).a.y().getPrimaryClip();
                        di2Var = primaryClip != null ? new di2(primaryClip) : null;
                        if (di2Var == jc3Var) {
                            return jc3Var;
                        }
                    }
                    return woiVar;
                }
                if (b3 == 1) {
                    d26.N(obj);
                    di2Var = obj;
                } else {
                    if (b3 != 2) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                    b40Var = obj;
                }
                b40Var2 = (b40) b40Var;
                if (b40Var2 != null && z2hVar.h()) {
                    z30 z30Var = new z30(h7e.V(z2hVar.l(), z2hVar.l().a.t.length()));
                    z30Var.c(b40Var2);
                    b40 b40VarJ = z30Var.j();
                    b40 b40VarU = h7e.U(z2hVar.l(), z2hVar.l().a.t.length());
                    z30 z30Var2 = new z30(b40VarJ);
                    z30Var2.c(b40VarU);
                    b40 b40VarJ2 = z30Var2.j();
                    int length = b40Var2.t.length() + h5h.g(z2hVar.l().b);
                    z2hVar.c.j(z2h.b(b40VarJ2, ual.c(length, length)));
                    z2hVar.r(c76.q);
                    z2hVar.a.e = true;
                }
                return woiVar;
                di2 di2Var2 = (di2) di2Var;
                if (di2Var2 != null) {
                    this.x = (byte) 2;
                    int i3 = 0;
                    ClipData.Item itemAt = di2Var2.a.getItemAt(0);
                    if (itemAt == null || (text = itemAt.getText()) == null) {
                        b40Var = null;
                    } else if (text instanceof Spanned) {
                        Spanned spanned = (Spanned) text;
                        Annotation[] annotationArr = (Annotation[]) spanned.getSpans(0, spanned.length(), Annotation.class);
                        ArrayList arrayList = new ArrayList();
                        annotationArr.getClass();
                        int length2 = annotationArr.length - 1;
                        if (length2 >= 0) {
                            int i4 = 0;
                            while (true) {
                                Annotation annotation = annotationArr[i4];
                                if (e77.i(annotation.getKey(), "androidx.compose.text.SpanStyle")) {
                                    int spanStart = spanned.getSpanStart(annotation);
                                    int spanEnd = spanned.getSpanEnd(annotation);
                                    String value = annotation.getValue();
                                    vjk vjkVar = new vjk();
                                    Parcel parcelObtain = Parcel.obtain();
                                    vjkVar.q = parcelObtain;
                                    byte[] bArrDecode = Base64.decode(value, i3);
                                    parcelObtain.unmarshall(bArrDecode, i3, bArrDecode.length);
                                    parcelObtain.setDataPosition(i3);
                                    Parcel parcel = (Parcel) vjkVar.q;
                                    ned nedVar = in2.u;
                                    long jE = rn3.e(0.0f, 0.0f, 0.0f, 0.0f, nedVar);
                                    i = i3;
                                    long jM = qt.M(Float.NaN, 0L);
                                    long jM2 = qt.M(Float.NaN, 0L);
                                    long jR = jE;
                                    long jS = jM;
                                    long jE2 = rn3.e(0.0f, 0.0f, 0.0f, 0.0f, nedVar);
                                    po5 po5Var = null;
                                    fo5 fo5Var = null;
                                    io5 io5Var = null;
                                    String string = null;
                                    ge1 ge1Var = null;
                                    f4h f4hVar = null;
                                    j0h j0hVar = null;
                                    wie wieVar = null;
                                    while (true) {
                                        if (parcel.dataAvail() > 1) {
                                            byte b4 = parcel.readByte();
                                            if (b4 == 1) {
                                                if (parcel.dataAvail() >= 8) {
                                                    jR = vjkVar.r();
                                                }
                                            } else if (b4 == 2) {
                                                if (parcel.dataAvail() >= 5) {
                                                    jS = vjkVar.s();
                                                }
                                            } else if (b4 == 3) {
                                                if (parcel.dataAvail() >= 4) {
                                                    po5Var = new po5(parcel.readInt());
                                                }
                                            } else if (b4 == 4) {
                                                if (parcel.dataAvail() >= 1) {
                                                    byte b5 = parcel.readByte();
                                                    fo5Var = new fo5((b5 == 0 || b5 != 1) ? i : 1);
                                                }
                                            } else if (b4 == 5) {
                                                if (parcel.dataAvail() >= 1) {
                                                    byte b6 = parcel.readByte();
                                                    if (b6 == 0) {
                                                        i2 = i;
                                                    } else if (b6 == 1) {
                                                        i2 = 65535;
                                                    } else if (b6 == 3) {
                                                        i2 = 2;
                                                    } else if (b6 == 2) {
                                                        i2 = 1;
                                                    } else {
                                                        i2 = i;
                                                    }
                                                    io5Var = new io5(i2);
                                                }
                                            } else if (b4 == 6) {
                                                string = parcel.readString();
                                            } else if (b4 == 7) {
                                                if (parcel.dataAvail() >= 5) {
                                                    jM2 = vjkVar.s();
                                                }
                                            } else if (b4 == 8) {
                                                if (parcel.dataAvail() >= 4) {
                                                    ge1Var = new ge1(parcel.readFloat());
                                                }
                                            } else if (b4 == 9) {
                                                if (parcel.dataAvail() >= 8) {
                                                    f4hVar = new f4h(parcel.readFloat(), parcel.readFloat());
                                                }
                                            } else if (b4 != 10) {
                                                if (b4 != 11) {
                                                    charSequence = text;
                                                    if (b4 == 12) {
                                                        if (parcel.dataAvail() >= 20) {
                                                            text = charSequence;
                                                            wieVar = new wie(vjkVar.r(), (((long) Float.floatToRawIntBits(parcel.readFloat())) << 32) | (((long) Float.floatToRawIntBits(parcel.readFloat())) & 4294967295L), parcel.readFloat());
                                                        }
                                                    }
                                                } else if (parcel.dataAvail() >= 4) {
                                                    int i5 = parcel.readInt();
                                                    int i6 = (i5 & 2) != 0 ? 1 : i;
                                                    int i7 = (i5 & 1) != 0 ? 1 : i;
                                                    j0h j0hVar2 = j0h.c;
                                                    if (i6 != 0) {
                                                        j0h j0hVar3 = j0h.d;
                                                        if (i7 != 0) {
                                                            List listO = bn1.O(j0hVar3, j0hVar2);
                                                            Integer numValueOf = Integer.valueOf(i);
                                                            int size = listO.size();
                                                            int i8 = i;
                                                            while (i8 < size) {
                                                                numValueOf = Integer.valueOf(numValueOf.intValue() | ((j0h) listO.get(i8)).a);
                                                                i8++;
                                                                text = text;
                                                            }
                                                            charSequence = text;
                                                            j0hVar = new j0h(numValueOf.intValue());
                                                        } else {
                                                            charSequence = text;
                                                            j0hVar = j0hVar3;
                                                        }
                                                    } else {
                                                        charSequence = text;
                                                        j0hVar = i7 != 0 ? j0hVar2 : j0h.b;
                                                    }
                                                }
                                                text = charSequence;
                                            } else if (parcel.dataAvail() >= 8) {
                                                jE2 = vjkVar.r();
                                            }
                                        }
                                        charSequence = text;
                                    }
                                    arrayList.add(new a40(spanStart, spanEnd, new f2g(jR, jS, po5Var, fo5Var, io5Var, (gn5) null, string, jM2, ge1Var, f4hVar, (pd8) null, jE2, j0hVar, wieVar, 49152)));
                                } else {
                                    charSequence = text;
                                    i = i3;
                                }
                                if (i4 != length2) {
                                    i4++;
                                    i3 = i;
                                    text = charSequence;
                                }
                            }
                        } else {
                            charSequence = text;
                        }
                        String string2 = charSequence.toString();
                        b40 b40Var3 = c40.a;
                        b40Var = new b40(arrayList.isEmpty() ? null : arrayList, string2);
                    } else {
                        b40Var = new b40(text.toString());
                    }
                    if (b40Var == jc3Var) {
                        return jc3Var;
                    }
                    b40Var2 = (b40) b40Var;
                    if (b40Var2 != null) {
                        z30 z30Var3 = new z30(h7e.V(z2hVar.l(), z2hVar.l().a.t.length()));
                        z30Var3.c(b40Var2);
                        b40 b40VarJ3 = z30Var3.j();
                        b40 b40VarU2 = h7e.U(z2hVar.l(), z2hVar.l().a.t.length());
                        z30 z30Var4 = new z30(b40VarJ3);
                        z30Var4.c(b40VarU2);
                        b40 b40VarJ4 = z30Var4.j();
                        int length3 = b40Var2.t.length() + h5h.g(z2hVar.l().b);
                        z2hVar.c.j(z2h.b(b40VarJ4, ual.c(length3, length3)));
                        z2hVar.r(c76.q);
                        z2hVar.a.e = true;
                    }
                }
                return woiVar;
        }
    }
}
