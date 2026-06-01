CREATE TABLE IF NOT EXISTS user_schema.user_profiles (
    id          BIGSERIAL PRIMARY KEY,
    user_id     BIGINT NOT NULL UNIQUE,
    first_name  VARCHAR(100) NOT NULL,
    last_name   VARCHAR(100) NOT NULL,
    phone       VARCHAR(20),
    address     TEXT,
    created_at  TIMESTAMP NOT NULL DEFAULT NOW(),
    updated_at  TIMESTAMP NOT NULL DEFAULT NOW()
);

CREATE TABLE IF NOT EXISTS user_schema.favorites (
    id          BIGSERIAL PRIMARY KEY,
    user_id     BIGINT NOT NULL,
    product_id  BIGINT NOT NULL,
    created_at  TIMESTAMP NOT NULL DEFAULT NOW(),
    UNIQUE(user_id, product_id)
);

CREATE TABLE IF NOT EXISTS user_schema.view_history (
    id          BIGSERIAL PRIMARY KEY,
    user_id     BIGINT NOT NULL,
    product_id  BIGINT NOT NULL,
    viewed_at   TIMESTAMP NOT NULL DEFAULT NOW()
);

CREATE INDEX idx_user_profiles_user_id ON user_schema.user_profiles(user_id);
CREATE INDEX idx_favorites_user_id ON user_schema.favorites(user_id);
CREATE INDEX idx_favorites_product_id ON user_schema.favorites(product_id);
CREATE INDEX idx_view_history_user_id ON user_schema.view_history(user_id);
CREATE INDEX idx_view_history_user_id_viewed_at ON user_schema.view_history(user_id, viewed_at DESC);
CREATE INDEX idx_view_history_product_id ON user_schema.view_history(product_id);