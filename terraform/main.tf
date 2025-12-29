# ==================== TERRAFORM CONFIGURATION ====================
# Infraestructura para Franchise API en AWS
# Incluye: VPC, ECS Fargate, DocumentDB (MongoDB compatible), ALB

terraform {
  required_version = ">= 1.0"
  
  required_providers {
    aws = {
      source  = "hashicorp/aws"
      version = "~> 5.0"
    }
  }
  
  # Backend para almacenar el estado (descomentar para producción)
  # backend "s3" {
  #   bucket         = "franchise-api-terraform-state"
  #   key            = "state/terraform.tfstate"
  #   region         = "us-east-1"
  #   encrypt        = true
  #   dynamodb_table = "franchise-api-terraform-locks"
  # }
}

provider "aws" {
  region = var.aws_region
  
  default_tags {
    tags = {
      Project     = "franchise-api"
      Environment = var.environment
      ManagedBy   = "terraform"
    }
  }
}
