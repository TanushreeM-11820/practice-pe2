// @A0321183N

public abstract class Value<T> {
  public abstract T getIfTrueValue();
  public abstract T getIfFalseValue();

  public abstract boolean isSequential();
  
  public static <T> Value<T> sequential(T value) {
    return new Sequential<>(value);
  }

  private static class Sequential<T> extends Value<T> {
    private T value;
    
    private Sequential(T value) {
      this.value = value;
    }

    @Override
    public T getIfTrueValue() {
      return this.value;
    }

    @Override
    public T getIfFalseValue() {
      return this.value;
    }

    @Override 
    public boolean isSequential() {
      return true;
    }

    @Override
    public String toString() {
      return this.value.toString();
    }
  }
}






