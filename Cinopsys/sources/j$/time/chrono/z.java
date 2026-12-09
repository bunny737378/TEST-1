package j$.time.chrono;

import j$.time.LocalDate;
import j$.time.LocalTime;
import j$.time.temporal.ChronoField;
import j$.time.temporal.Temporal;
import j$.time.temporal.TemporalField;
import j$.time.temporal.TemporalUnit;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-46bc6fe1e2735a28e8252689524a6edbbdca3d98bc1e3eff23de6a6ca0fecdb7 */
/* JADX INFO: loaded from: classes4.dex */
public final class z extends c {
    private static final long serialVersionUID = 1300372329181994526L;
    public final transient LocalDate a;

    public z(LocalDate localDate) {
        Objects.requireNonNull(localDate, "isoDate");
        this.a = localDate;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new b0((byte) 7, this);
    }

    @Override // j$.time.chrono.c
    public final ChronoLocalDate H(long j) {
        return Z(this.a.plusDays(j));
    }

    @Override // j$.time.chrono.ChronoLocalDate
    public final ChronoLocalDateTime K(LocalTime localTime) {
        return new e(this, localTime);
    }

    @Override // j$.time.chrono.ChronoLocalDate
    public final j N() {
        return X() >= 1 ? a0.ROC : a0.BEFORE_ROC;
    }

    @Override // j$.time.chrono.c
    public final ChronoLocalDate O(long j) {
        return Z(this.a.plusMonths(j));
    }

    @Override // j$.time.chrono.c, j$.time.chrono.ChronoLocalDate
    public final ChronoLocalDate Q(j$.time.temporal.m mVar) {
        return (z) super.Q(mVar);
    }

    @Override // j$.time.chrono.c
    public final ChronoLocalDate U(long j) {
        return Z(this.a.f0(j));
    }

    public final int X() {
        return this.a.getYear() - 1911;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x004d  */
    /* JADX WARN: Code duplicated, block: B:18:0x005f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:19:0x0061 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x006e  */
    /* JADX WARN: Code duplicated, block: B:24:0x007f  */
    /* JADX WARN: Code duplicated, block: B:26:0x008c  */
    /* JADX WARN: Code duplicated, block: B:28:0x0095  */
    /* JADX WARN: Code duplicated, block: B:29:0x0098  */
    @Override // j$.time.chrono.c, j$.time.chrono.ChronoLocalDate, j$.time.temporal.Temporal
    /* JADX INFO: renamed from: Y, reason: merged with bridge method [inline-methods] */
    public final z a(long j, TemporalField temporalField) {
        int iA;
        int i;
        int i2;
        if (!(temporalField instanceof ChronoField)) {
            return (z) super.a(j, temporalField);
        }
        ChronoField chronoField = (ChronoField) temporalField;
        if (j(chronoField) == j) {
            return this;
        }
        int[] iArr = y.a;
        int i3 = iArr[chronoField.ordinal()];
        if (i3 == 4) {
            iA = x.d.z(chronoField).a(j, chronoField);
            i = iArr[chronoField.ordinal()];
            if (i != 4) {
                LocalDate localDate = this.a;
                if (X() >= 1) {
                    i2 = iA + 1911;
                } else {
                    i2 = 1912 - iA;
                }
                return Z(localDate.j0(i2));
            }
            if (i != 6) {
                return Z(this.a.j0(iA + 1911));
            }
            if (i == 7) {
                return Z(this.a.j0(1912 - X()));
            }
        } else {
            if (i3 == 5) {
                x.d.z(chronoField).b(j, chronoField);
                return Z(this.a.plusMonths(j - (((((long) X()) * 12) + ((long) this.a.getMonthValue())) - 1)));
            }
            if (i3 == 6 || i3 == 7) {
                iA = x.d.z(chronoField).a(j, chronoField);
                i = iArr[chronoField.ordinal()];
                if (i != 4) {
                    LocalDate localDate2 = this.a;
                    if (X() >= 1) {
                        i2 = iA + 1911;
                    } else {
                        i2 = 1912 - iA;
                    }
                    return Z(localDate2.j0(i2));
                }
                if (i != 6) {
                    return Z(this.a.j0(iA + 1911));
                }
                if (i == 7) {
                    return Z(this.a.j0(1912 - X()));
                }
            }
        }
        return Z(this.a.a(j, temporalField));
    }

    public final z Z(LocalDate localDate) {
        return localDate.equals(this.a) ? this : new z(localDate);
    }

    @Override // j$.time.chrono.c, j$.time.chrono.ChronoLocalDate, j$.time.temporal.Temporal
    public final ChronoLocalDate b(long j, TemporalUnit temporalUnit) {
        return (z) super.b(j, temporalUnit);
    }

    @Override // j$.time.chrono.c, j$.time.chrono.ChronoLocalDate, j$.time.temporal.Temporal
    /* JADX INFO: renamed from: c */
    public final Temporal l(LocalDate localDate) {
        return (z) super.l(localDate);
    }

    @Override // j$.time.chrono.c, j$.time.chrono.ChronoLocalDate, j$.time.temporal.Temporal
    public final ChronoLocalDate d(long j, TemporalUnit temporalUnit) {
        return (z) super.d(j, temporalUnit);
    }

    @Override // j$.time.chrono.c, j$.time.chrono.ChronoLocalDate
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof z) {
            return this.a.equals(((z) obj).a);
        }
        return false;
    }

    @Override // j$.time.chrono.ChronoLocalDate
    public final Chronology g() {
        return x.d;
    }

    @Override // j$.time.chrono.c, j$.time.chrono.ChronoLocalDate
    public final int hashCode() {
        x.d.getClass();
        return (-1990173233) ^ this.a.hashCode();
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long j(TemporalField temporalField) {
        if (!(temporalField instanceof ChronoField)) {
            return temporalField.O(this);
        }
        int i = y.a[((ChronoField) temporalField).ordinal()];
        if (i == 4) {
            int iX = X();
            if (iX < 1) {
                iX = 1 - iX;
            }
            return iX;
        }
        if (i == 5) {
            return ((((long) X()) * 12) + ((long) this.a.getMonthValue())) - 1;
        }
        if (i == 6) {
            return X();
        }
        if (i != 7) {
            return this.a.j(temporalField);
        }
        return X() < 1 ? 0 : 1;
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final j$.time.temporal.p k(TemporalField temporalField) {
        if (!(temporalField instanceof ChronoField)) {
            return temporalField.B(this);
        }
        if (!i(temporalField)) {
            throw new j$.time.temporal.o(j$.time.c.a("Unsupported field: ", temporalField));
        }
        ChronoField chronoField = (ChronoField) temporalField;
        int i = y.a[chronoField.ordinal()];
        if (i == 1 || i == 2 || i == 3) {
            return this.a.k(temporalField);
        }
        if (i != 4) {
            return x.d.z(chronoField);
        }
        j$.time.temporal.p pVar = ChronoField.YEAR.b;
        return j$.time.temporal.p.f(1L, X() <= 0 ? (-pVar.a) + 1912 : pVar.d - 1911);
    }

    @Override // j$.time.chrono.c, j$.time.chrono.ChronoLocalDate
    public final ChronoLocalDate l(j$.time.temporal.k kVar) {
        return (z) super.l(kVar);
    }

    @Override // j$.time.chrono.ChronoLocalDate
    public final long toEpochDay() {
        return this.a.toEpochDay();
    }

    @Override // j$.time.chrono.c, j$.time.chrono.ChronoLocalDate, j$.time.temporal.Temporal
    public final Temporal b(long j, TemporalUnit temporalUnit) {
        return (z) super.b(j, temporalUnit);
    }

    @Override // j$.time.chrono.c, j$.time.chrono.ChronoLocalDate, j$.time.temporal.Temporal
    public final Temporal d(long j, TemporalUnit temporalUnit) {
        return (z) super.d(j, temporalUnit);
    }
}
